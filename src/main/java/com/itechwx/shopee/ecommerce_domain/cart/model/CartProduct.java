package com.itechwx.shopee.ecommerce_domain.cart.model;

import com.fasterxml.jackson.annotation.JsonIgnore;
import com.itechwx.shopee.ecommerce_domain.common.model.BaseEntity;
import jakarta.persistence.*;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Getter
@Setter
@NoArgsConstructor
@Entity
@Table(
        name = "cart_products",
        uniqueConstraints = @UniqueConstraint(columnNames = {"cart_product_cart_id", "cart_product_product_id"})
)
public class CartProduct extends BaseEntity {

    @Column(name = "cart_product_product_id", nullable = false)
    private String productId;

    @Column(name = "cart_product_shop_id", nullable = false)
    private String shopId;

    @Column(name = "cart_product_quantity")
    private Integer quantity;

    @Column(name = "cart_product_name")
    private String name;

    @Column(name = "cart_product_price")
    private Double price;

    @Column(name = "cart_product_cart_id", nullable = false)
    private String cartId;

    @JsonIgnore
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "cart_product_cart_id", insertable = false, updatable = false)
    private Cart cart;
}
