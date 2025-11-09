package com.itechwx.shopee.ecommerce_domain.product.model;

import jakarta.persistence.*;

import java.util.ArrayList;
import java.util.List;
import java.util.UUID;

public class Category {

    @Id
    private String id = UUID.randomUUID().toString();

    @Column(name = "name", length = 50)
    private String name;

    @Column(name = "sort")
    private Integer sort;

    @Column(name = "is_active", nullable = false)
    private Boolean isActive = true;

    @Column(name = "created_at", nullable = false)
    private Long createdAt = System.currentTimeMillis();

    @Column(name = "updated_at", nullable = false)
    private Long updatedAt = System.currentTimeMillis();

    @OneToMany(cascade = CascadeType.ALL, orphanRemoval = true)
    private List<CategoryClosureTable> categoryClosureTables = new ArrayList<CategoryClosureTable>();

    @OneToMany(cas)
}
