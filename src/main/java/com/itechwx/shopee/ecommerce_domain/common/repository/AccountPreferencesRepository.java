package com.itechwx.shopee.ecommerce_domain.common.repository;

import com.itechwx.shopee.ecommerce_domain.common.model.AccountPreferences;
import org.springframework.data.jpa.repository.JpaRepository;

public interface AccountPreferencesRepository extends JpaRepository<AccountPreferences, String> {
}
