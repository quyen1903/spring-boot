package com.itechwx.shopee.ecommerce_domain.product.model;

import jakarta.persistence.EmbeddedId;
import jakarta.persistence.Entity;
import jakarta.persistence.Table;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Getter
@Setter
@NoArgsConstructor
@Entity
@Table(name = "category_brand")
public class CategoryBrand {

    @EmbeddedId
    private CategoryBrandId id = new CategoryBrandId();
}
