package com.itechwx.shopee.ecommerce_domain.cart.repository;

import com.itechwx.shopee.ecommerce_domain.cart.model.Cart;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

public interface CartRepository extends JpaRepository<Cart, String> {
    Optional<Cart> findByUserId(String userId);
}
