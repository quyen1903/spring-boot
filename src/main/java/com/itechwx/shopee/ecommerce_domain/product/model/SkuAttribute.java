package com.itechwx.shopee.ecommerce_domain.product.model;

import com.itechwx.shopee.ecommerce_domain.common.model.BaseEntity;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Table;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Getter
@Setter
@NoArgsConstructor
@Entity
@Table(name = "sku_attributes")
public class SkuAttribute extends BaseEntity {

    @Column(length = 50)
    private String name;

    @Column(length = 2000)
    private String options;

    private Integer sort;
}
