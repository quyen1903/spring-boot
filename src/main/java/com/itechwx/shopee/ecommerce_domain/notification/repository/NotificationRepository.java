package com.itechwx.shopee.ecommerce_domain.notification.repository;

import com.itechwx.shopee.ecommerce_domain.notification.model.Notification;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface NotificationRepository extends JpaRepository<Notification, String> {
    List<Notification> findByThreadIdOrderByCreatedAtDesc(String threadId);
}
