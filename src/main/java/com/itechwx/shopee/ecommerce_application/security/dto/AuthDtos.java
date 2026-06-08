package com.itechwx.shopee.ecommerce_application.security.dto;

import com.itechwx.shopee.ecommerce_domain.common.model.enums.Sex;

import java.time.LocalDate;
import java.util.Map;

public final class AuthDtos {

    private AuthDtos() {
    }

    public record RegisterUserRequest(
            String username,
            String email,
            String password,
            String name,
            String avatar,
            String phone,
            String address,
            String timezone,
            String language,
            LocalDate dateOfBirth,
            Sex sex,
            String currency,
            String theme,
            String profileVisibility,
            Boolean emailNotifications,
            Boolean smsNotifications,
            Boolean pushNotifications,
            Boolean dataSharing,
            String deviceName
    ) {
    }

    public record RegisterShopRequest(
            String name,
            String phone,
            String address,
            String timezone,
            String language,
            String email,
            String password,
            String username,
            String businessName,
            String businessType,
            String taxId,
            String businessAddress,
            String currency,
            String theme,
            Boolean emailNotifications,
            Boolean smsNotifications,
            Boolean pushNotifications
    ) {
    }

    public record LoginRequest(
            String email,
            String password,
            String deviceId,
            String deviceName,
            String userAgent,
            String ipAddress
    ) {
    }

    public record RefreshRequest(String accountId, String deviceId, String refreshToken) {
    }

    public record ForgotPasswordRequest(String email) {
    }

    public record ResetPasswordRequest(String token, String password) {
    }

    public record AuthResponse(
            Map<String, Object> account,
            String notificationThreadId,
            String accessToken,
            String refreshToken,
            String deviceId
    ) {
    }
}
