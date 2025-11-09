package com.itechwx.shopee.ecommerce_domain.product.model;

import jakarta.persistence.*;

import java.util.List;
import java.util.UUID;

public class Spu {
    @Id
    private String Id = UUID.randomUUID().toString();

    @Column(length = 100, unique = true, nullable = false)
    private String name;

    @Column(length = 200)
    private String intro;

    @Column(name = "brand_id", nullable = false)
    private String brandId;

    @ElementCollection
    @CollectionTable(name = "spu_images", joinColumns = @JoinColumn(name = "spu_id"))
    @Column(name = "image_url", length = 1000)
    private List<String> images;

    @Column(name = "after_sales_service", length = 50)
    private String afterSalesService;

    @Column(columnDefinition = "TEXT")
    private String content;

    @Column(name = "attribute_list", length = 3000)
    private String attributeList;

    @Column(name = "is_marketable")
    private Boolean isMarketable = false;

    private Integer status = 0; // 0: Unaudited, 1: Reviewed, 2: Review failed

    @Column(name = "shop_business_id", nullable = false)
    private String shopBusinessId;

    @Column(name = "is_active")
    private Boolean isActive = true;

    @Column(name = "created_at")
    private Long createdAt = System.currentTimeMillis();

    @Column(name = "updated_at")
    private Long updatedAt = System.currentTimeMillis();

    // Relationships
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "brand_id", insertable = false, updatable = false)
    private Brand brand;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "category_id", insertable = false, updatable = false)
    private Category category;

    @OneToMany(mappedBy = "spu", cascade = CascadeType.ALL, fetch = FetchType.LAZY)
    private List<Sku> skus;

    @OneToMany(mappedBy = "spu", cascade = CascadeType.ALL, fetch = FetchType.LAZY)
    private List<Comment> comments;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "shop_business_id", insertable = false, updatable = false)
    private ShopBusiness shopBusiness;

}
