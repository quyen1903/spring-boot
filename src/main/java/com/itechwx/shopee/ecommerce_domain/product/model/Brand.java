package com.itechwx.shopee.ecommerce_domain.product.model;

import jakarta.persistence.Column;
import jakarta.persistence.Id;

import java.util.UUID;

public class Brand {
    @Id
    private String id = UUID.randomUUID().toString();

    @Column(name = "name", length = 50)
    private String name;

    @Column(name = "image", length = 100)
    private String image = "";

    @Column(name = "initial")
    private String initial = "";

    @Column(name = "sort")
    private Integer sort = 10;

    @Column(name = "is_active", nullable = false)
    private Boolean isActive = true;

    @Column(name = "created_at", nullable = false)
    private Long createdAt = System.currentTimeMillis();

    @Column(name = "updated_at", nullable = false)
    private Long updatedAt = System.currentTimeMillis();

}
