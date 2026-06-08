package com.itechwx.shopee.ecommerce_domain.inventory.repository;

import com.itechwx.shopee.ecommerce_domain.inventory.model.Inventory;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

public interface InventoryRepository extends JpaRepository<Inventory, String> {
    Optional<Inventory> findByInventoryProductId(String inventoryProductId);
}
