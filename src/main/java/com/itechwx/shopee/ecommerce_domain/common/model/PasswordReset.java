package com.itechwx.shopee.ecommerce_domain.common.model;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Index;
import jakarta.persistence.Table;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.time.LocalDateTime;

@Getter
@Setter
@NoArgsConstructor
@Entity
@Table(name = "password_resets", indexes = {
        @Index(columnList = "token"),
        @Index(columnList = "auth_id"),
        @Index(columnList = "expires_at")
})
public class PasswordReset extends BaseEntity {

    @Column(name = "auth_id", nullable = false)
    private String authId;

    @Column(unique = true, nullable = false)
    private String token;

    @Column(name = "token_hash", nullable = false)
    private String tokenHash;

    @Column(name = "requested_at")
    private LocalDateTime requestedAt = LocalDateTime.now();

    @Column(name = "expires_at", nullable = false)
    private LocalDateTime expiresAt;

    @Column(name = "is_used")
    private Boolean used = false;

    @Column(name = "used_at")
    private LocalDateTime usedAt;

    @Column(name = "attempt_count")
    private Integer attemptCount = 0;

    @Column(name = "max_attempts")
    private Integer maxAttempts = 5;

    @Column(name = "is_blocked")
    private Boolean blocked = false;
}
