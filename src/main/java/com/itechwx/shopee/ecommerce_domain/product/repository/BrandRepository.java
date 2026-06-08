package com.itechwx.shopee.ecommerce_domain.product.repository;

import com.itechwx.shopee.ecommerce_domain.product.model.Brand;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

public interface BrandRepository extends JpaRepository<Brand, String> {
    Optional<Brand> findByName(String name);
}
