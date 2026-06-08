package com.itechwx.shopee.ecommerce_application.security.service;

import com.itechwx.shopee.ecommerce_application.security.dto.AuthDtos;
import com.itechwx.shopee.ecommerce_domain.common.model.*;
import com.itechwx.shopee.ecommerce_domain.common.model.enums.AccountType;
import com.itechwx.shopee.ecommerce_domain.common.model.enums.AuthMethod;
import com.itechwx.shopee.ecommerce_domain.common.model.enums.Sex;
import com.itechwx.shopee.ecommerce_domain.common.repository.*;
import com.itechwx.shopee.ecommerce_domain.notification.model.NotificationThread;
import com.itechwx.shopee.ecommerce_domain.notification.repository.NotificationThreadRepository;
import jakarta.transaction.Transactional;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.List;
import java.util.Map;
import java.util.UUID;

@Service
@RequiredArgsConstructor
public class AuthApplicationService {

    private final AccountRepository accountRepository;
    private final AccountAuthenticationRepository authenticationRepository;
    private final AccountProfileRepository profileRepository;
    private final AccountPreferencesRepository preferencesRepository;
    private final AccountSecurityRepository securityRepository;
    private final UserBehaviorRepository userBehaviorRepository;
    private final ShopBusinessRepository shopBusinessRepository;
    private final KeyTokenRepository keyTokenRepository;
    private final PasswordResetRepository passwordResetRepository;
    private final NotificationThreadRepository notificationThreadRepository;
    private final PasswordEncoder passwordEncoder;

    @Transactional
    public AuthDtos.AuthResponse registerUser(AuthDtos.RegisterUserRequest request) {
        String email = normalizeEmail(request.email());
        assertEmailAvailable(email);

        Account account = createAccount(AccountType.USER);
        AccountAuthentication authentication = createAuthentication(account, email, request.username(), request.password());
        AccountProfile profile = createProfile(account, request.name(), request.avatar(), request.phone(), request.address(), request.timezone(), request.language());
        createPreferences(account, request.language(), request.currency(), request.theme(), request.profileVisibility(),
                request.emailNotifications(), request.smsNotifications(), request.pushNotifications(), request.dataSharing());
        createSecurity(account, List.of("USER"), List.of("user:read", "user:write"));
        createUserBehavior(account, request.dateOfBirth(), request.sex());
        NotificationThread thread = createNotificationThread(account);

        return issueTokens(account, authentication, profile.getName(), thread.getId(), null);
    }

    @Transactional
    public AuthDtos.AuthResponse registerShop(AuthDtos.RegisterShopRequest request) {
        String email = normalizeEmail(request.email());
        assertEmailAvailable(email);

        Account account = createAccount(AccountType.SHOP);
        AccountAuthentication authentication = createAuthentication(account, email, request.username(), request.password());
        
        AccountProfile profile = createProfile(
            account,
            request.name(),
            null,
            request.phone(),
            request.address(),
            request.timezone(),
            request.language()
        );
        
        createPreferences(
            account,
            request.language(),
            request.currency(),
            request.theme(),
            "public",
            request.emailNotifications(),
            request.smsNotifications(),
            request.pushNotifications(),
            false
        );
        
        createSecurity(
            account,
            List.of("SHOP"),
            List.of(
                "shop:read",
                "shop:write",
                "product:write"
            )
        );
        
        createShopBusiness(
            account,
            request.businessName(),
            request.businessType(),
            request.taxId(),
            request.businessAddress()
        );
        
        NotificationThread thread = createNotificationThread(account);

        return issueTokens(account, authentication, profile.getName(), thread.getId(), null);
    }

    @Transactional
    public AuthDtos.AuthResponse login(AuthDtos.LoginRequest request, AccountType expectedAccountType) {
        String email = normalizeEmail(request.email());
        AccountAuthentication authentication = authenticationRepository.findByEmail(email)
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.UNAUTHORIZED, "Invalid email or password"));

        Account account = authentication.getAccount();
        if (!expectedAccountType.equals(account.getAccountType())) {
            throw new ResponseStatusException(HttpStatus.FORBIDDEN, "Account type is not allowed for this login endpoint");
        }
        if (!passwordEncoder.matches(request.password(), authentication.getPasswordHash())) {
            throw new ResponseStatusException(HttpStatus.UNAUTHORIZED, "Invalid email or password");
        }

        authentication.setLastLoginAt(System.currentTimeMillis());
        authentication.setLoginCount(authentication.getLoginCount() + 1);
        authenticationRepository.save(authentication);

        String profileName = profileRepository.findById(account.getId())
                .map(AccountProfile::getName)
                .orElse(null);
        String notificationThreadId = notificationThreadRepository.findByAccountId(account.getId())
                .map(NotificationThread::getId)
                .orElse(null);

        return issueTokens(account, authentication, profileName, notificationThreadId, request.deviceId());
    }

    @Transactional
    public AuthDtos.AuthResponse refresh(AuthDtos.RefreshRequest request) {
        KeyToken keyToken = keyTokenRepository.findByRefreshToken(request.refreshToken())
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.UNAUTHORIZED, "Refresh token is invalid"));
        if (request.accountId() != null && !request.accountId().equals(keyToken.getAuthId())) {
            throw new ResponseStatusException(HttpStatus.UNAUTHORIZED, "Refresh token does not belong to account");
        }
        if (request.deviceId() != null && !request.deviceId().equals(keyToken.getDeviceId())) {
            throw new ResponseStatusException(HttpStatus.UNAUTHORIZED, "Refresh token does not belong to device");
        }

        AccountAuthentication authentication = authenticationRepository.findById(keyToken.getAuthId())
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.UNAUTHORIZED, "Account not found"));
        Account account = authentication.getAccount();
        String profileName = profileRepository.findById(account.getId()).map(AccountProfile::getName).orElse(null);
        String notificationThreadId = notificationThreadRepository.findByAccountId(account.getId()).map(NotificationThread::getId).orElse(null);
        return issueTokens(account, authentication, profileName, notificationThreadId, keyToken.getDeviceId());
    }

    @Transactional
    public Map<String, Object> logout(String refreshToken) {
        keyTokenRepository.deleteByRefreshToken(refreshToken);
        return Map.of("message", "Logged out");
    }

    @Transactional
    public Map<String, Object> forgotPassword(AuthDtos.ForgotPasswordRequest request) {
        AccountAuthentication authentication = authenticationRepository.findByEmail(normalizeEmail(request.email()))
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "Email not found"));
        String token = UUID.randomUUID().toString();
        PasswordReset passwordReset = new PasswordReset();
        passwordReset.setAuthId(authentication.getAccountId());
        passwordReset.setToken(token);
        passwordReset.setTokenHash(passwordEncoder.encode(token));
        passwordReset.setExpiresAt(LocalDateTime.now().plusMinutes(30));
        passwordResetRepository.save(passwordReset);
        return Map.of("message", "Password reset token created", "token", token);
    }

    @Transactional
    public Map<String, Object> resetPassword(AuthDtos.ResetPasswordRequest request) {
        PasswordReset passwordReset = passwordResetRepository.findByToken(request.token())
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.BAD_REQUEST, "Reset token is invalid"));
        if (Boolean.TRUE.equals(passwordReset.getUsed()) || passwordReset.getExpiresAt().isBefore(LocalDateTime.now())) {
            throw new ResponseStatusException(HttpStatus.BAD_REQUEST, "Reset token is expired or already used");
        }
        AccountAuthentication authentication = authenticationRepository.findById(passwordReset.getAuthId())
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "Account not found"));
        authentication.setPasswordHash(passwordEncoder.encode(request.password()));
        authenticationRepository.save(authentication);

        passwordReset.setUsed(true);
        passwordReset.setUsedAt(LocalDateTime.now());
        passwordResetRepository.save(passwordReset);
        return Map.of("message", "Password has been reset");
    }

    public Map<String, Object> validatePasswordResetToken(String token) {
        boolean valid = passwordResetRepository.findByToken(token)
                .filter(reset -> !Boolean.TRUE.equals(reset.getUsed()))
                .filter(reset -> reset.getExpiresAt().isAfter(LocalDateTime.now()))
                .isPresent();
        return Map.of("valid", valid);
    }

    private Account createAccount(AccountType type) {
        Account account = new Account();
        account.setAccountType(type);
        return accountRepository.save(account);
    }

    private AccountAuthentication createAuthentication(Account account, String email, String username, String rawPassword) {
        AccountAuthentication authentication = new AccountAuthentication();
        authentication.setAccount(account);
        authentication.setUsername(blankToNull(username));
        authentication.setEmail(email);
        authentication.setPasswordHash(passwordEncoder.encode(rawPassword));
        authentication.setAuthMethod(AuthMethod.EMAIL_PASSWORD);
        return authenticationRepository.save(authentication);
    }

    private AccountProfile createProfile(Account account, String name, String avatar, String phone, String address, String timezone, String language) {
        AccountProfile profile = new AccountProfile();
        profile.setAccount(account);
        profile.setName(name == null || name.isBlank() ? account.getAccountType().name().toLowerCase() : name);
        profile.setAvatar(blankToNull(avatar));
        profile.setPhone(blankToNull(phone));
        profile.setAddress(blankToNull(address));
        profile.setTimezone(blankToNull(timezone));
        profile.setLanguage(defaultString(language, "en"));
        return profileRepository.save(profile);
    }

    private void createPreferences(Account account, String language, String currency, String theme, String visibility,
                                   Boolean emailNotifications, Boolean smsNotifications, Boolean pushNotifications, Boolean dataSharing) {
        AccountPreferences preferences = new AccountPreferences();
        preferences.setAccount(account);
        preferences.setLanguage(defaultString(language, "en"));
        preferences.setCurrency(defaultString(currency, "USD"));
        preferences.setTheme(defaultString(theme, "light"));
        preferences.setProfileVisibility(defaultString(visibility, "public"));
        preferences.setEmailNotifications(defaultBoolean(emailNotifications, true));
        preferences.setSmsNotifications(defaultBoolean(smsNotifications, false));
        preferences.setPushNotifications(defaultBoolean(pushNotifications, true));
        preferences.setDataSharing(defaultBoolean(dataSharing, false));
        preferencesRepository.save(preferences);
    }

    private void createSecurity(Account account, List<String> roles, List<String> permissions) {
        AccountSecurity security = new AccountSecurity();
        security.setAccount(account);
        security.setRoles(roles);
        security.setPermissions(permissions);
        securityRepository.save(security);
    }

    private void createUserBehavior(Account account, LocalDate dateOfBirth, Sex sex) {
        UserBehavior behavior = new UserBehavior();
        behavior.setAccount(account);
        behavior.setDateOfBirth(dateOfBirth == null ? LocalDate.ofEpochDay(0) : dateOfBirth);
        behavior.setSex(sex == null ? Sex.FEMALE : sex);
        userBehaviorRepository.save(behavior);
    }

    private void createShopBusiness(Account account, String businessName, String businessType, String taxId, String businessAddress) {
        ShopBusiness business = new ShopBusiness();
        business.setAccount(account);
        business.setBusinessName(requireText(businessName, "businessName is required"));
        business.setBusinessType(requireText(businessType, "businessType is required"));
        business.setTaxId(blankToNull(taxId));
        business.setBusinessAddress(blankToNull(businessAddress));
        shopBusinessRepository.save(business);
    }

    private NotificationThread createNotificationThread(Account account) {
        NotificationThread thread = new NotificationThread();
        thread.setAccountId(account.getId());
        return notificationThreadRepository.save(thread);
    }

    private AuthDtos.AuthResponse issueTokens(Account account, AccountAuthentication authentication, String profileName, String notificationThreadId, String deviceId) {
        String resolvedDeviceId = deviceId == null || deviceId.isBlank() ? UUID.randomUUID().toString() : deviceId;
        String accessToken = "access_" + UUID.randomUUID();
        String refreshToken = "refresh_" + UUID.randomUUID();

        KeyToken keyToken = keyTokenRepository.findByAuthIdAndDeviceId(authentication.getAccountId(), resolvedDeviceId)
                .orElseGet(KeyToken::new);
        keyToken.setAuthId(authentication.getAccountId());
        keyToken.setDeviceId(resolvedDeviceId);
        keyToken.setPublicKey("local-session");
        keyToken.setRefreshToken(refreshToken);
        keyToken.setExpiresAt(System.currentTimeMillis() + 604_800_000L);
        keyTokenRepository.save(keyToken);

        Map<String, Object> accountPayload = Map.of(
                "id", account.getId(),
                "accountType", account.getAccountType(),
                "name", profileName == null ? "" : profileName
        );
        return new AuthDtos.AuthResponse(accountPayload, notificationThreadId, accessToken, refreshToken, resolvedDeviceId);
    }

    private void assertEmailAvailable(String email) {
        if (authenticationRepository.existsByEmail(email)) {
            throw new ResponseStatusException(HttpStatus.CONFLICT, "Account already exists");
        }
    }

    private String normalizeEmail(String email) {
        return requireText(email, "email is required").toLowerCase().trim();
    }

    private String requireText(String value, String message) {
        if (value == null || value.isBlank()) {
            throw new ResponseStatusException(HttpStatus.BAD_REQUEST, message);
        }
        return value.trim();
    }

    private String blankToNull(String value) {
        return value == null || value.isBlank() ? null : value.trim();
    }

    private String defaultString(String value, String fallback) {
        return value == null || value.isBlank() ? fallback : value;
    }

    private Boolean defaultBoolean(Boolean value, boolean fallback) {
        return value == null ? fallback : value;
    }
}
