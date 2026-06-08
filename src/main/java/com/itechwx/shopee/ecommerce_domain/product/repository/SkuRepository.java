package com.itechwx.shopee.ecommerce_domain.product.repository;

import com.itechwx.shopee.ecommerce_domain.product.model.Sku;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;
import java.util.Optional;

public interface SkuRepository extends JpaRepository<Sku, String> {
    Optional<Sku> findFirstBySpuIdAndAttributes(String spuId, String attributes);
    List<Sku> findBySpuIdAndIsActiveTrue(String spuId);
    Optional<Sku> findFirstBySpuIdAndIsActiveTrue(String spuId);
}
