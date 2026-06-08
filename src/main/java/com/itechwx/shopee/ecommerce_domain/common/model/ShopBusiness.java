package com.itechwx.shopee.ecommerce_domain.common.model;

import com.fasterxml.jackson.annotation.JsonIgnore;
import jakarta.persistence.*;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.math.BigDecimal;

@Getter
@Setter
@NoArgsConstructor
@Entity
@Table(name = "shop_business")
public class ShopBusiness {

    @Id
    @Column(name = "account_id")
    private String accountId;

    @JsonIgnore
    @OneToOne(fetch = FetchType.LAZY)
    @MapsId
    @JoinColumn(name = "account_id")
    private Account account;

    @Column(name = "business_name", nullable = false)
    private String businessName;

    @Column(name = "business_type", nullable = false)
    private String businessType;

    @Column(name = "tax_id")
    private String taxId;

    @Column(name = "business_address")
    private String businessAddress;

    @Column(name = "total_sales", precision = 19, scale = 2)
    private BigDecimal totalSales = BigDecimal.ZERO;

    @Column(name = "total_orders")
    private Integer totalOrders = 0;

    private Double rating = 0.0;

    @Column(name = "created_at", nullable = false)
    private Long createdAt = System.currentTimeMillis();

    @Column(name = "updated_at", nullable = false)
    private Long updatedAt = System.currentTimeMillis();

    @PreUpdate
    void preUpdate() {
        updatedAt = System.currentTimeMillis();
    }
}
