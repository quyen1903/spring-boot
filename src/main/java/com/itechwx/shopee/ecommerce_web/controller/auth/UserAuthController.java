package com.itechwx.shopee.ecommerce_web.controller.auth;

import com.itechwx.shopee.ecommerce_application.security.dto.AuthDtos;
import com.itechwx.shopee.ecommerce_application.security.service.AuthApplicationService;
import com.itechwx.shopee.ecommerce_domain.common.model.enums.AccountType;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

import java.util.Map;

@RestController
@RequiredArgsConstructor
@RequestMapping("/auth/user")
public class UserAuthController {

    private final AuthApplicationService authApplicationService;

    @PostMapping("/loginManual")
    public AuthDtos.AuthResponse loginUser(@RequestBody AuthDtos.LoginRequest body) {
        return authApplicationService.login(body, AccountType.USER);
    }

    @PostMapping("/logout")
    public Map<String, Object> logoutUser(
            @RequestHeader(name = "X-Refresh-Token", required = false) String refreshHeader,
            @RequestBody(required = false) Map<String, String> body
    ) {
        return authApplicationService.logout(resolveRefreshToken(refreshHeader, body));
    }

    @PostMapping("/handlerRefreshToken")
    public AuthDtos.AuthResponse handleRefreshToken(@RequestBody AuthDtos.RefreshRequest body) {
        return authApplicationService.refresh(body);
    }

    @PostMapping("/forgot-password")
    public Map<String, Object> forgotPassword(@RequestBody AuthDtos.ForgotPasswordRequest body) {
        return authApplicationService.forgotPassword(body);
    }

    @PostMapping("/reset-password")
    public Map<String, Object> resetPassword(@RequestBody AuthDtos.ResetPasswordRequest body) {
        return authApplicationService.resetPassword(body);
    }

    @GetMapping("/validate-reset-token")
    public Map<String, Object> validateResetToken(@RequestParam String token) {
        return authApplicationService.validatePasswordResetToken(token);
    }

    private String resolveRefreshToken(String refreshHeader, Map<String, String> body) {
        if (refreshHeader != null && !refreshHeader.isBlank()) {
            return refreshHeader;
        }
        return body == null ? null : body.get("refreshToken");
    }
}
