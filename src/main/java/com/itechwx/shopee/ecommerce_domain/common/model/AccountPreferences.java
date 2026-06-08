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
@Table(name = "account_preferences")
public class AccountPreferences {

    @Id
    @Column(name = "account_id")
    private String accountId;

    @JsonIgnore
    @OneToOne(fetch = FetchType.LAZY)
    @MapsId
    @JoinColumn(name = "account_id")
    private Account account;

    @Column(name = "email_notifications")
    private Boolean emailNotifications = true;

    @Column(name = "sms_notifications")
    private Boolean smsNotifications = false;

    @Column(name = "push_notifications")
    private Boolean pushNotifications = true;

    @Column(name = "profile_visibility")
    private String profileVisibility = "public";

    @Column(name = "data_sharing")
    private Boolean dataSharing = false;

    private String theme = "light";
    private String language = "en";
    private String currency = "USD";

    @Column(name = "created_at", nullable = false)
    private Long createdAt = System.currentTimeMillis();

    @Column(name = "updated_at", nullable = false)
    private Long updatedAt = System.currentTimeMillis();

    @PreUpdate
    void preUpdate() {
        updatedAt = System.currentTimeMillis();
    }
}
