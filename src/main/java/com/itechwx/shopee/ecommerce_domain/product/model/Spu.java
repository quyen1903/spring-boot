package com.itechwx.shopee.ecommerce_domain.product.model;

import com.fasterxml.jackson.annotation.JsonIgnore;
import com.itechwx.shopee.ecommerce_domain.common.model.BaseEntity;
import com.itechwx.shopee.ecommerce_domain.common.model.ShopBusiness;
import com.itechwx.shopee.ecommerce_domain.comment.model.Comment;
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
@Table(name = "spu")
public class Spu extends BaseEntity {

    @Column(length = 100, nullable = false)
    private String name;

    @Column(length = 200)
    private String intro;

    @Column(name = "brand_id", nullable = false)
    private String brandId;

    @Column(name = "category_id", nullable = false)
    private String categoryId;

    @ElementCollection
    @CollectionTable(name = "spu_images", joinColumns = @JoinColumn(name = "spu_id"))
    @Column(name = "image_url", length = 1000)
    private List<String> images = new ArrayList<>();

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

    @JsonIgnore
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "brand_id", insertable = false, updatable = false)
    private Brand brand;

    @JsonIgnore
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "category_id", insertable = false, updatable = false)
    private Category category;

    @JsonIgnore
    @OneToMany(mappedBy = "spu", cascade = CascadeType.ALL, fetch = FetchType.LAZY)
    private List<Sku> skus = new ArrayList<>();

    @JsonIgnore
    @OneToMany(mappedBy = "spu", cascade = CascadeType.ALL, fetch = FetchType.LAZY)
    private List<Comment> comments = new ArrayList<>();

    @JsonIgnore
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "shop_business_id", insertable = false, updatable = false)
    private ShopBusiness shopBusiness;

}
