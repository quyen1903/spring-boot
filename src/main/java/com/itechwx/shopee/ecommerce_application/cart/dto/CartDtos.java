package com.itechwx.shopee.ecommerce_application.cart.dto;

import java.util.List;

public final class CartDtos {

    private CartDtos() {
    }

    public record ProductLineRequest(
            String productId,
            String shopId,
            Integer quantity,
            Integer oldQuantity,
            String name,
            Double price
    ) {
    }

    public record CreateCartRequest(String userId, ProductLineRequest product) {
    }

    public record ShopOrderRequest(String shopId, List<ProductLineRequest> itemProducts, Integer version) {
    }

    public record UpdateCartRequest(String userId, List<ShopOrderRequest> shopOrderIds) {
    }

    public record DeleteCartProductRequest(String userId, String productId) {
    }
}
