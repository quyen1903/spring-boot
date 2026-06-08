package com.itechwx.shopee.ecommerce_domain.inventory.model;

import com.fasterxml.jackson.annotation.JsonIgnore;
import com.itechwx.shopee.ecommerce_domain.common.model.BaseEntity;
import com.itechwx.shopee.ecommerce_domain.common.model.ShopBusiness;
import com.itechwx.shopee.ecommerce_domain.product.model.Sku;
import jakarta.persistence.*;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Getter
@Setter
@NoArgsConstructor
@Entity
@Table(name = "inventories")
public class Inventory extends BaseEntity {

    @Column(name = "inventory_location")
    private String inventoryLocation = "unKnow";

    @Column(name = "inventory_stock")
    private Integer inventoryStock;

    @Column(name = "inventory_product_id", unique = true, nullable = false)
    private String inventoryProductId;

    @Column(name = "shop_business_id", nullable = false)
    private String shopBusinessId;

    @JsonIgnore
    @OneToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "inventory_product_id", insertable = false, updatable = false)
    private Sku inventoryProduct;

    @JsonIgnore
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "shop_business_id", insertable = false, updatable = false)
    private ShopBusiness shopBusiness;
}
