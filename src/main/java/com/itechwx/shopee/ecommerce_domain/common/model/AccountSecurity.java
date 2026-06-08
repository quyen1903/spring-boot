package com.itechwx.shopee.ecommerce_domain.common.model;

import com.fasterxml.jackson.annotation.JsonIgnore;
import jakarta.persistence.*;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.util.ArrayList;
import java.util.List;

@Getter
@Setter
@NoArgsConstructor
@Entity
@Table(name = "account_security")
public class AccountSecurity {

    @Id
    @Column(name = "account_id")
    private String accountId;

    @JsonIgnore
    @OneToOne(fetch = FetchType.LAZY)
    @MapsId
    @JoinColumn(name = "account_id")
    private Account account;

    @ElementCollection
    @CollectionTable(name = "account_security_roles", joinColumns = @JoinColumn(name = "account_id"))
    @Column(name = "role")
    private List<String> roles = new ArrayList<>();

    @ElementCollection
    @CollectionTable(name = "account_security_permissions", joinColumns = @JoinColumn(name = "account_id"))
    @Column(name = "permission")
    private List<String> permissions = new ArrayList<>();

    @Column(name = "two_factor_enabled")
    private Boolean twoFactorEnabled = false;

    @Column(name = "two_factor_secret")
    private String twoFactorSecret;

    @ElementCollection
    @CollectionTable(name = "account_security_backup_codes", joinColumns = @JoinColumn(name = "account_id"))
    @Column(name = "backup_code")
    private List<String> backupCodes = new ArrayList<>();

    @Column(name = "failed_login_attempts")
    private Integer failedLoginAttempts = 0;

    @Column(name = "locked_until")
    private Long lockedUntil;

    @Column(name = "suspicious_activity")
    private Boolean suspiciousActivity = false;

    @Column(name = "created_at", nullable = false)
    private Long createdAt = System.currentTimeMillis();

    @Column(name = "updated_at", nullable = false)
    private Long updatedAt = System.currentTimeMillis();

    @PreUpdate
    void preUpdate() {
        updatedAt = System.currentTimeMillis();
    }
}
