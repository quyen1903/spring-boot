package com.itechwx.shopee.ecommerce_domain.discount.model;

import com.fasterxml.jackson.annotation.JsonIgnore;
import com.itechwx.shopee.ecommerce_domain.common.model.BaseEntity;
import com.itechwx.shopee.ecommerce_domain.common.model.ShopBusiness;
import com.itechwx.shopee.ecommerce_domain.discount.model.enums.DiscountAppliesTo;
import jakarta.persistence.*;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

@Getter
@Setter
@NoArgsConstructor
@Entity
@Table(name = "discounts")
public class Discount extends BaseEntity {

    @Column(name = "discount_name", nullable = false)
    private String discountName;

    @Column(name = "discount_description")
    private String discountDescription;

    @Column(name = "discount_type", nullable = false)
    private String discountType = "fixed_amount";

    @Column(name = "discount_value", nullable = false)
    private Double discountValue;

    @Column(name = "discount_code", unique = true, nullable = false)
    private String discountCode;

    @Column(name = "discount_start_dates", nullable = false)
    private LocalDateTime discountStartDates;

    @Column(name = "discount_end_dates", nullable = false)
    private LocalDateTime discountEndDates;

    @Column(name = "discount_max_uses")
    private Integer discountMaxUses;

    @Column(name = "discount_uses_count")
    private Integer discountUsesCount = 0;

    @ElementCollection
    @CollectionTable(name = "discount_users_used", joinColumns = @JoinColumn(name = "discount_id"))
    @Column(name = "account_id")
    private List<String> discountUsersUsed = new ArrayList<>();

    @Column(name = "discount_max_uses_per_user")
    private Integer discountMaxUsesPerUser = 0;

    @Column(name = "discount_min_order_value")
    private Double discountMinOrderValue = 0.0;

    @Column(name = "discount_shop", nullable = false)
    private String discountShopId;

    @Column(name = "discount_is_active")
    private Boolean discountIsActive = true;

    @Enumerated(EnumType.STRING)
    @Column(name = "discount_applies_to")
    private DiscountAppliesTo discountAppliesTo = DiscountAppliesTo.all;

    @ElementCollection
    @CollectionTable(name = "discount_product_ids", joinColumns = @JoinColumn(name = "discount_id"))
    @Column(name = "product_id")
    private List<String> discountProductIds = new ArrayList<>();

    @JsonIgnore
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "discount_shop", insertable = false, updatable = false)
    private ShopBusiness discountShop;
}
