package com.itechwx.shopee.ecommerce_domain.inventory.model;

import com.itechwx.shopee.ecommerce_domain.common.model.BaseEntity;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Table;
import jakarta.persistence.UniqueConstraint;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.time.LocalDateTime;

@Getter
@Setter
@NoArgsConstructor
@Entity
@Table(
        name = "reservation_inventories",
        uniqueConstraints = @UniqueConstraint(columnNames = {"inventory_id", "user_id"})
)
public class ReservationInventory extends BaseEntity {

    @Column(name = "inventory_id", nullable = false)
    private String inventoryId;

    @Column(name = "user_id", nullable = false)
    private String userId;

    @Column(nullable = false)
    private Integer quantity;

    @Column(name = "expired_at", nullable = false)
    private LocalDateTime expiredAt;

    @Column(name = "is_confirmed")
    private Boolean confirmed = false;

    private Boolean valid = true;
}
