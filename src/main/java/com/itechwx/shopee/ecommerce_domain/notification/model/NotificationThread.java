package com.itechwx.shopee.ecommerce_domain.notification.model;

import com.fasterxml.jackson.annotation.JsonIgnore;
import com.itechwx.shopee.ecommerce_domain.common.model.Account;
import com.itechwx.shopee.ecommerce_domain.common.model.BaseEntity;
import jakarta.persistence.*;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.util.ArrayList;
import java.util.List;

@Getter
@Setter
@NoArgsConstructor
@Entity
@Table(name = "notification_threads")
public class NotificationThread extends BaseEntity {

    @Column(name = "noti_thread_user_id", unique = true, nullable = false)
    private String accountId;

    @JsonIgnore
    @OneToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "noti_thread_user_id", insertable = false, updatable = false)
    private Account account;

    @JsonIgnore
    @OneToMany(mappedBy = "thread", cascade = CascadeType.ALL, fetch = FetchType.LAZY)
    private List<Notification> notifications = new ArrayList<>();
}
