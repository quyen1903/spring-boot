package com.itechwx.shopee.ecommerce_domain.common.model;

import com.itechwx.shopee.ecommerce_domain.common.model.enums.AccountType;
import com.itechwx.shopee.ecommerce_domain.common.model.enums.Status;
import com.itechwx.shopee.ecommerce_domain.notification.model.Notification;
import com.itechwx.shopee.ecommerce_domain.notification.model.NotificationThread;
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
@Table(name = "accounts")
public class Account extends BaseEntity {

    @Enumerated(EnumType.STRING)
    @Column(name = "account_type", nullable = false)
    private AccountType accountType;

    @Enumerated(EnumType.STRING)
    @Column(nullable = false)
    private Status status = Status.ACTIVE;

    @JsonIgnore
    @OneToOne(mappedBy = "account", cascade = CascadeType.ALL, fetch = FetchType.LAZY)
    private AccountAuthentication authentication;

    @JsonIgnore
    @OneToOne(mappedBy = "account", cascade = CascadeType.ALL, fetch = FetchType.LAZY)
    private AccountProfile profile;

    @JsonIgnore
    @OneToOne(mappedBy = "account", cascade = CascadeType.ALL, fetch = FetchType.LAZY)
    private AccountPreferences preferences;

    @JsonIgnore
    @OneToOne(mappedBy = "account", cascade = CascadeType.ALL, fetch = FetchType.LAZY)
    private AccountSecurity security;

    @JsonIgnore
    @OneToOne(mappedBy = "account", cascade = CascadeType.ALL, fetch = FetchType.LAZY)
    private UserBehavior userBehavior;

    @JsonIgnore
    @OneToOne(mappedBy = "account", cascade = CascadeType.ALL, fetch = FetchType.LAZY)
    private ShopBusiness shopBusiness;

    @JsonIgnore
    @OneToOne(mappedBy = "account", cascade = CascadeType.ALL, fetch = FetchType.LAZY)
    private NotificationThread notificationThread;

    @JsonIgnore
    @OneToMany(mappedBy = "sender", fetch = FetchType.LAZY)
    private List<Notification> notifications = new ArrayList<>();

    public boolean isUser() {
        return AccountType.USER.equals(this.accountType);
    }

    public boolean isShop() {
        return AccountType.SHOP.equals(this.accountType);
    }

    public boolean isAdmin() {
        return AccountType.ADMIN.equals(this.accountType) || AccountType.SUPER_ADMIN.equals(this.accountType);
    }

}
