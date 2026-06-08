package com.itechwx.shopee.ecommerce_domain.common.repository;

import com.itechwx.shopee.ecommerce_domain.common.model.AccountAuthentication;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

public interface AccountAuthenticationRepository extends JpaRepository<AccountAuthentication, String> {
    Optional<AccountAuthentication> findByEmail(String email);
    boolean existsByEmail(String email);
    boolean existsByUsername(String username);
}
