package com.itechwx.shopee.ecommerce_domain.product.model;

import jakarta.persistence.Column;

public class CategoryClosureTable {

    @Column(name = "ancestor_id")
    private String ancestorId;

    @Column(name = "descendant_id")
    private String descendantId;

    @Column(name = "depth")
    private Integer depth;


}
