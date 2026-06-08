package com.itechwx.shopee.ecommerce_domain.common.model;

import com.fasterxml.jackson.annotation.JsonIgnore;
import com.itechwx.shopee.ecommerce_domain.common.model.enums.Sex;
import jakarta.persistence.*;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.time.LocalDate;

@Getter
@Setter
@NoArgsConstructor
@Entity
@Table(name = "user_behavior")
public class UserBehavior {

    @Id
    @Column(name = "account_id")
    private String accountId;

    @JsonIgnore
    @OneToOne(fetch = FetchType.LAZY)
    @MapsId
    @JoinColumn(name = "account_id")
    private Account account;

    @Column(name = "loyalty_points")
    private Integer loyaltyPoints = 0;

    @Column(name = "membership_tier")
    private String membershipTier = "bronze";

    @Enumerated(EnumType.STRING)
    private Sex sex = Sex.FEMALE;

    @Column(columnDefinition = "TEXT")
    private String preferences = "{}";

    @Column(name = "date_of_birth")
    private LocalDate dateOfBirth = LocalDate.ofEpochDay(0);

    @Column(name = "created_at", nullable = false)
    private Long createdAt = System.currentTimeMillis();

    @Column(name = "updated_at", nullable = false)
    private Long updatedAt = System.currentTimeMillis();

    @PreUpdate
    void preUpdate() {
        updatedAt = System.currentTimeMillis();
    }
}
