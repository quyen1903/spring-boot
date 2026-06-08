package com.itechwx.shopee.ecommerce_domain.common.model;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Table;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.time.LocalDateTime;

@Getter
@Setter
@NoArgsConstructor
@Entity
@Table(name = "device_session")
public class DeviceSession extends BaseEntity {

    @Column(name = "account_id", nullable = false)
    private String accountId;

    @Column(name = "device_id", unique = true, nullable = false)
    private String deviceId;

    @Column(name = "device_name")
    private String deviceName;

    @Column(name = "last_login")
    private LocalDateTime lastLogin = LocalDateTime.now();
}
