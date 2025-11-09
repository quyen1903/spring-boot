package com.itechwx.shopee.ecommerce_domain.common.model;

import com.itechwx.shopee.ecommerce_domain.common.model.enums.AuthMethod;
import jakarta.persistence.*;

import java.util.List;

@Entity
@Table(name = "account_authentication")
public class AccountAuthentication {

    @Id
    private String accountId;

    @OneToOne(fetch = FetchType.LAZY)
    @MapsId
    @JoinColumn(name = "account_id")
    private Account account;

    @Column(unique = true)
    private String username;

    @Column(unique = true, nullable = false)
    private String email;

    @Column(name = "password_hash")
    private String passwordHash;

    @Column(name = "password_salt")
    private String passwordSalt;

    @Enumerated(EnumType.STRING)
    @Column(name = "auth_method")
    private AuthMethod authmethod = AuthMethod.EMAIL_PASSWORD;

    @Column(name = "is_verified")
    private Boolean isVerified = false;

    @Column(name = "last-login_at")
    private Long lastLoginAt;

    @Column(name = "is_active")
    private Boolean isActive = true;

    @Column(name = "created_at")
    private Long createdAt = System.currentTimeMillis();

    @Column(name = "updated_at")
    private Long updatedAt = System.currentTimeMillis();

    @OneToOne(mappedBy = "authentication", cascade = CascadeType.ALL, fetch = FetchType.LAZY)
    private List<SocialAuthentication> socialAuth;
}
