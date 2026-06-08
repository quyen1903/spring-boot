package com.itechwx.shopee.ecommerce_domain.cart.model;

import com.fasterxml.jackson.annotation.JsonIgnore;
import com.itechwx.shopee.ecommerce_domain.cart.model.enums.CartState;
import com.itechwx.shopee.ecommerce_domain.common.model.BaseEntity;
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
@Table(name = "carts")
public class Cart extends BaseEntity {

    @Enumerated(EnumType.STRING)
    @Column(name = "cart_state")
    private CartState state = CartState.ACTIVE;

    @Column(name = "cart_count_product")
    private Integer countProduct = 0;

    @Column(name = "cart_user_id", unique = true, nullable = false)
    private String userId;

    @JsonIgnore
    @OneToMany(mappedBy = "cart", cascade = CascadeType.ALL, orphanRemoval = true, fetch = FetchType.LAZY)
    private List<CartProduct> cartProducts = new ArrayList<>();
}
