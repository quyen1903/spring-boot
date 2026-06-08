package com.itechwx.shopee.ecommerce_domain.product.model;

import jakarta.persistence.Column;
import jakarta.persistence.Embeddable;
import lombok.AllArgsConstructor;
import lombok.EqualsAndHashCode;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.io.Serializable;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@EqualsAndHashCode
@Embeddable
public class CategoryBrandId implements Serializable {

    @Column(name = "brand_id")
    private String brandId;

    @Column(name = "category_id")
    private String categoryId;
}
