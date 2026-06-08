package com.itechwx.shopee.ecommerce_domain.product.model;

import com.fasterxml.jackson.annotation.JsonIgnore;
import com.itechwx.shopee.ecommerce_domain.common.model.BaseEntity;
import com.itechwx.shopee.ecommerce_domain.inventory.model.Inventory;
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
@Table(name = "sku", indexes = {
        @Index(columnList = "status"),
        @Index(name = "updated", columnList = "updated_at")
})
public class Sku extends BaseEntity {

    @Column(length = 200, nullable = false)
    private String name;

    private Integer price = 1;
    private Integer stock = 100;

    @Column(length = 200)
    private String image;

    @ElementCollection
    @CollectionTable(name = "sku_images", joinColumns = @JoinColumn(name = "sku_id"))
    @Column(name = "image_url", length = 2000)
    private List<String> images = new ArrayList<>();

    @Column(name = "spu_id", length = 60, nullable = false)
    private String spuId;

    @Column(name = "brand_name", length = 100)
    private String brandName;

    @Column(length = 200)
    private String attributes;

    private Integer status = 1;

    @JsonIgnore
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "spu_id", insertable = false, updatable = false)
    private Spu spu;

    @JsonIgnore
    @OneToOne(mappedBy = "inventoryProduct", fetch = FetchType.LAZY)
    private Inventory inventory;
}
