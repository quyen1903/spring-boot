package com.itechwx.shopee.ecommerce_domain.common.repository;

import com.itechwx.shopee.ecommerce_domain.common.model.Account;
import org.springframework.data.jpa.repository.JpaRepository;

public interface AccountRepository extends JpaRepository<Account,String> {}
