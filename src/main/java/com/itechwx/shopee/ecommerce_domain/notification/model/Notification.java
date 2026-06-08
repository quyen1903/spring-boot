package com.itechwx.shopee.ecommerce_domain.notification.model;

import com.fasterxml.jackson.annotation.JsonIgnore;
import com.itechwx.shopee.ecommerce_domain.common.model.Account;
import com.itechwx.shopee.ecommerce_domain.common.model.BaseEntity;
import com.itechwx.shopee.ecommerce_domain.notification.model.enums.NotificationType;
import jakarta.persistence.*;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Getter
@Setter
@NoArgsConstructor
@Entity
@Table(name = "notifications")
public class Notification extends BaseEntity {

    @Enumerated(EnumType.STRING)
    @Column(name = "noti_type")
    private NotificationType type;

    @Column(name = "noti_sender_id", nullable = false)
    private String senderId;

    @Column(name = "noti_thread_id", nullable = false)
    private String threadId;

    @Column(name = "noti_content", nullable = false, columnDefinition = "TEXT")
    private String content;

    @Column(name = "noti_option", columnDefinition = "TEXT")
    private String option = "{}";

    @Column(name = "notification_status")
    private String status = "unread";

    @Column(name = "noti_product_id")
    private String productId;

    @Column(name = "noti_discount_id")
    private String discountId;

    @JsonIgnore
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "noti_sender_id", insertable = false, updatable = false)
    private Account sender;

    @JsonIgnore
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "noti_thread_id", insertable = false, updatable = false)
    private NotificationThread thread;
}
