package com.itechwx.shopee.ecommerce_domain.cart.repository;

import com.itechwx.shopee.ecommerce_domain.cart.model.CartProduct;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;
import java.util.Optional;

public interface CartProductRepository extends JpaRepository<CartProduct, String> {
    long countByCartId(String cartId);
    Optional<CartProduct> findByCartIdAndProductIdAndIsActiveTrue(String cartId, String productId);
    Optional<CartProduct> findByCartIdAndProductId(String cartId, String productId);
    List<CartProduct> findByCartId(String cartId);
    void deleteByCartId(String cartId);
}
