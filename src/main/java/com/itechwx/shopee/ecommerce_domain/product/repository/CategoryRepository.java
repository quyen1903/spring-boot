package com.itechwx.shopee.ecommerce_domain.product.repository;

import com.itechwx.shopee.ecommerce_domain.product.model.Category;
import org.springframework.data.jpa.repository.JpaRepository;

public interface CategoryRepository extends JpaRepository<Category, String> {
}
