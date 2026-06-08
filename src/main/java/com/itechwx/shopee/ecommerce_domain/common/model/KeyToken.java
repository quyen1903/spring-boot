package com.itechwx.shopee.ecommerce_domain.common.model;

import com.fasterxml.jackson.annotation.JsonIgnore;
import jakarta.persistence.*;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Getter
@Setter
@NoArgsConstructor
@Entity
@Table(
        name = "key_tokens",
        uniqueConstraints = @UniqueConstraint(columnNames = {"auth_id", "device_id"})
)
public class KeyToken extends BaseEntity {

    @Column(name = "auth_id", nullable = false)
    private String authId;

    @Column(name = "device_id", nullable = false)
    private String deviceId;

    @Column(name = "public_key", columnDefinition = "TEXT")
    private String publicKey;

    @Column(name = "refresh_token", columnDefinition = "TEXT", nullable = false)
    private String refreshToken;

    @Column(name = "expires_at")
    private Long expiresAt;

    @JsonIgnore
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "auth_id", insertable = false, updatable = false)
    private AccountAuthentication authentication;
}
