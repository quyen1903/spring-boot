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
@Table(name = "refresh_tokens_used", indexes = {
        @Index(columnList = "refresh_token"),
        @Index(columnList = "key_token_id")
})
public class RefreshTokenUsed extends BaseEntity {

    @Column(name = "key_token_id", nullable = false)
    private String keyTokenId;

    @Column(name = "refresh_token", columnDefinition = "TEXT", nullable = false)
    private String token;

    @Column(name = "used_at")
    private LocalDateTime usedAt = LocalDateTime.now();

    private String reason;

    @Column(name = "user_agent")
    private String userAgent;

    @Column(name = "ip_address")
    private String ipAddress;

    @Column(name = "device_info")
    private String deviceInfo;
}
