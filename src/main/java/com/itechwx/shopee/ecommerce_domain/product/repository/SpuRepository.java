package com.itechwx.shopee.ecommerce_domain.product.repository;

import com.itechwx.shopee.ecommerce_domain.product.model.Spu;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;
import java.util.Optional;

public interface SpuRepository extends JpaRepository<Spu, String> {
    Optional<Spu> findFirstByNameAndCategoryIdAndBrandIdAndShopBusinessIdAndIsActiveTrue(String name, String categoryId, String brandId, String shopBusinessId);
    Optional<Spu> findFirstByIdAndShopBusinessIdAndIsActiveTrue(String id, String shopBusinessId);
    List<Spu> findByShopBusinessIdAndStatusAndIsActiveTrueOrderByCreatedAtDesc(String shopBusinessId, Integer status, Pageable pageable);
    List<Spu> findByShopBusinessIdAndStatusAndIsMarketableTrueAndIsActiveTrueOrderByCreatedAtDesc(String shopBusinessId, Integer status, Pageable pageable);
    List<Spu> findByStatusAndIsMarketableTrueAndIsActiveTrueOrderByCreatedAtDesc(Integer status, Pageable pageable);
    List<Spu> findByIsActiveTrueOrderByCreatedAtDesc(Pageable pageable);
    List<Spu> findByNameContainingIgnoreCaseOrIntroContainingIgnoreCaseOrContentContainingIgnoreCase(String name, String intro, String content, Pageable pageable);
    List<Spu> findByNameContainingIgnoreCaseOrIntroContainingIgnoreCase(String name, String intro, Pageable pageable);
}
