package com.itechwx.shopee.ecommerce_domain.common.repository;

import com.itechwx.shopee.ecommerce_domain.common.model.KeyToken;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

public interface KeyTokenRepository extends JpaRepository<KeyToken, String> {
    Optional<KeyToken> findByRefreshToken(String refreshToken);
    Optional<KeyToken> findByAuthIdAndDeviceId(String authId, String deviceId);
    void deleteByRefreshToken(String refreshToken);
}
