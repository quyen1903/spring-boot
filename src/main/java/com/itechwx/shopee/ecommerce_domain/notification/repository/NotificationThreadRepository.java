package com.itechwx.shopee.ecommerce_domain.notification.repository;

import com.itechwx.shopee.ecommerce_domain.notification.model.NotificationThread;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

public interface NotificationThreadRepository extends JpaRepository<NotificationThread, String> {
    Optional<NotificationThread> findByAccountId(String accountId);
}
