package com.itechwx.shopee.ecommerce_domain.common.repository;

import com.itechwx.shopee.ecommerce_domain.common.model.Account;
import com.itechwx.shopee.ecommerce_domain.common.model.enums.AccountType;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface AccountRepository extends JpaRepository<Account, String> {
    List<Account> findByAccountType(AccountType accountType);
}
