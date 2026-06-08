package com.itechwx.shopee.ecommerce_domain.common.repository;

import com.itechwx.shopee.ecommerce_domain.common.model.ShopBusiness;
import org.springframework.data.jpa.repository.JpaRepository;

public interface ShopBusinessRepository extends JpaRepository<ShopBusiness, String> {
}
