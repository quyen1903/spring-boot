package com.itechwx.shopee.ecommerce_domain.order.model;

import com.itechwx.shopee.ecommerce_domain.common.model.enums.OrderStatus;
import jakarta.persistence.*;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.Map;
import java.util.UUID;
//import com.oracle.bmc.model.internal.JsonConverter;

//we dont need to add constructor, java automatically add constructor for us
public class Order {
    @Id
    private String id = UUID.randomUUID().toString();

    @Column(name = "user_id", nullable = false)
    private String userId;

    @Enumerated
    private OrderStatus orderStatus;

    @Column(name = "total_discount", precision = 10, scale = 2)
    private BigDecimal totalDiscount;

    @Column(name = "shipping_fee")
    private String shippingFee;

    @Column(name = "shipping_street")
    private String shippingStreet;

    @Column(name = "total_price", precision = 10, scale = 2)
    private BigDecimal totalPrice;

//    @Column(name = "payment_info", columnDefinition = "TEXT")
//    @Convert(converter = JsonConverter.class)
//    private Map<String, Object> paymentInfo;

    @Column(name = "payment_intent_id")
    private String paymentIntentId;

    @Column(name = "expired_at")
    private LocalDateTime expiredAt;

    @Column(name = "shop_business_id", nullable = false)
    private String shopBusinessId;

    @Column(name = "is_active")
    private Boolean isActive = true;

    @Column(name = "created_at")
    private Long createdAt = System.currentTimeMillis();

    @Column(name = "updated_at")
    private Long updatedAt = System.currentTimeMillis();

    //constructor just to remmember how to declare constructor, nothing special
    Order(){}
}
