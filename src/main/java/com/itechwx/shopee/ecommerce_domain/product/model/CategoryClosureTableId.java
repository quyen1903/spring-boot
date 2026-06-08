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
public class CategoryClosureTableId implements Serializable {

    @Column(name = "ancestor_id")
    private String ancestorId;

    @Column(name = "descendant_id")
    private String descendantId;
}
