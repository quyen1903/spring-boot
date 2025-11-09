package com.itechwx.shopee.ecommerce_domain.common.model;

import com.itechwx.shopee.ecommerce_domain.common.model.enums.AccountType;
import com.itechwx.shopee.ecommerce_domain.common.model.enums.Status;
import jakarta.persistence.*;
import java.util.ArrayList;
import java.util.UUID;

@Entity
@Table(name = "accounts")
public class Account {

    @Id
    private String id = UUID.randomUUID().toString();

    @Enumerated(EnumType.STRING)
    @Column(name = "account_type", nullable = false)
    private AccountType accountType;

    @Enumerated(EnumType.STRING)
    @Column(nullable = false)
    private Status status = Status.ACTIVE;

    @Column(name = "is_active", nullable = false)
    private Boolean isActive = true;

    @Column(name = "created_at", nullable = false)
    private Long createdAt = System.currentTimeMillis();

    @Column(name = "updated_at", nullable = false)
    private Long updatedAt = System.currentTimeMillis();

    //this is seperate concern relation
    @OneToOne(mappedBy = "account", cascade = CascadeType.ALL, fetch = FetchType.LAZY)
    private AccountAuthentication accountAuthentication;



    @PreUpdate
    public void preUpdate() {
        this.updatedAt = System.currentTimeMillis();
    }

    // Helper methods
    public boolean isUser() { return AccountType.USER.equals(this.accountType); }
    public boolean isShop() { return AccountType.SHOP.equals(this.accountType); }
    public boolean isAdmin() { return AccountType.ADMIN.equals(this.accountType); }



}
