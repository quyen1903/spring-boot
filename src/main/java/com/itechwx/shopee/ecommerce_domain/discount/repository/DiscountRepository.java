package com.itechwx.shopee.ecommerce_domain.discount.repository;

import com.itechwx.shopee.ecommerce_domain.discount.model.Discount;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;
import java.util.Optional;

public interface DiscountRepository extends JpaRepository<Discount, String> {
    Optional<Discount> findByDiscountCodeAndDiscountShopId(String discountCode, String discountShopId);
    List<Discount> findByDiscountShopIdAndDiscountIsActiveTrueOrderByCreatedAtAsc(String discountShopId, Pageable pageable);
    void deleteByDiscountCodeAndDiscountShopId(String discountCode, String discountShopId);
}
