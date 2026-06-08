package com.itechwx.shopee.ecommerce_domain.common.repository;

import com.itechwx.shopee.ecommerce_domain.common.model.UserBehavior;
import org.springframework.data.jpa.repository.JpaRepository;

public interface UserBehaviorRepository extends JpaRepository<UserBehavior, String> {
}
