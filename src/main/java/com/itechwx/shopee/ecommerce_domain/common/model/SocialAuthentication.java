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
        name = "social_authentication",
        uniqueConstraints = {
                @UniqueConstraint(columnNames = {"auth_id", "provider"}),
                @UniqueConstraint(columnNames = {"provider", "provider_id"})
        }
)
public class SocialAuthentication extends BaseEntity {

    @Column(name = "auth_id", nullable = false)
    private String authId;

    @Column(nullable = false)
    private String provider;

    @Column(name = "provider_id", nullable = false)
    private String providerId;

    @Column(name = "provider_email")
    private String providerEmail;

    @Column(name = "access_token", columnDefinition = "TEXT")
    private String accessToken;

    @Column(name = "refresh_token", columnDefinition = "TEXT")
    private String refreshToken;

    @Column(name = "expires_at")
    private Long expiresAt;

    @JsonIgnore
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "auth_id", insertable = false, updatable = false)
    private AccountAuthentication authentication;

}
