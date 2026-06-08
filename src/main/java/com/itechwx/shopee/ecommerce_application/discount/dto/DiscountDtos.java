package com.itechwx.shopee.ecommerce_application.discount.dto;

import com.itechwx.shopee.ecommerce_domain.discount.model.enums.DiscountAppliesTo;

import java.util.List;

public final class DiscountDtos {

    private DiscountDtos() {
    }

    public record CreateDiscountRequest(
            String discountName,
            String discountDescription,
            String discountType,
            Double discountValue,
            String discountCode,
            String discountStartDates,
            String discountEndDates,
            Integer discountMaxUses,
            Integer discountUsesCount,
            List<String> discountUsersUsed,
            Integer discountMaxUsesPerUser,
            Double discountMinOrderValue,
            Boolean discountIsActive,
            DiscountAppliesTo discountAppliesTo,
            List<String> discountProductIds
    ) {
    }

    public record DiscountProductRequest(String productId, Integer quantity, Double price) {
    }

    public record AmountDiscountRequest(
            String discountCode,
            String discountUserId,
            String discountShopId,
            List<DiscountProductRequest> discountProducts
    ) {
    }

    public record DeleteDiscountRequest(String discountShopId, String discountCode) {
    }
}
