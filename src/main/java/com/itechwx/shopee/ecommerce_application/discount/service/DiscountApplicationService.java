package com.itechwx.shopee.ecommerce_application.discount.service;

import com.itechwx.shopee.ecommerce_application.discount.dto.DiscountDtos;
import com.itechwx.shopee.ecommerce_domain.common.repository.ShopBusinessRepository;
import com.itechwx.shopee.ecommerce_domain.discount.model.Discount;
import com.itechwx.shopee.ecommerce_domain.discount.model.enums.DiscountAppliesTo;
import com.itechwx.shopee.ecommerce_domain.discount.repository.DiscountRepository;
import com.itechwx.shopee.ecommerce_domain.product.model.Spu;
import com.itechwx.shopee.ecommerce_domain.product.repository.SpuRepository;
import jakarta.transaction.Transactional;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.PageRequest;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;

@Service
@RequiredArgsConstructor
public class DiscountApplicationService {

    private final DiscountRepository discountRepository;
    private final ShopBusinessRepository shopBusinessRepository;
    private final SpuRepository spuRepository;

    @Transactional
    public Discount createDiscountCode(DiscountDtos.CreateDiscountRequest request, String shopId) {
        String resolvedShopId = requireText(shopId, "shopId is required");
        shopBusinessRepository.findById(resolvedShopId)
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "Shop business not found"));

        LocalDateTime start = parseDateTime(request.discountStartDates(), "discountStartDates is required");
        LocalDateTime end = parseDateTime(request.discountEndDates(), "discountEndDates is required");
        if (!start.isBefore(end)) {
            throw new ResponseStatusException(HttpStatus.BAD_REQUEST, "Start date must be before end date");
        }
        if (end.isBefore(LocalDateTime.now())) {
            throw new ResponseStatusException(HttpStatus.BAD_REQUEST, "Discount code has expired");
        }

        discountRepository.findByDiscountCodeAndDiscountShopId(request.discountCode(), resolvedShopId)
                .filter(Discount::getDiscountIsActive)
                .ifPresent(existing -> {
                    throw new ResponseStatusException(HttpStatus.BAD_REQUEST, "Discount existed");
                });

        Discount discount = new Discount();
        discount.setDiscountName(requireText(request.discountName(), "discountName is required"));
        discount.setDiscountDescription(request.discountDescription());
        discount.setDiscountType(defaultString(request.discountType(), "fixed_amount"));
        discount.setDiscountValue(request.discountValue() == null ? 0.0 : request.discountValue());
        discount.setDiscountCode(requireText(request.discountCode(), "discountCode is required"));
        discount.setDiscountStartDates(start);
        discount.setDiscountEndDates(end);
        discount.setDiscountMaxUses(request.discountMaxUses() == null ? 0 : request.discountMaxUses());
        discount.setDiscountUsesCount(request.discountUsesCount() == null ? 0 : request.discountUsesCount());
        discount.setDiscountUsersUsed(request.discountUsersUsed() == null ? new ArrayList<>() : new ArrayList<>(request.discountUsersUsed()));
        discount.setDiscountMaxUsesPerUser(request.discountMaxUsesPerUser() == null ? 0 : request.discountMaxUsesPerUser());
        discount.setDiscountMinOrderValue(request.discountMinOrderValue() == null ? 0.0 : request.discountMinOrderValue());
        discount.setDiscountShopId(resolvedShopId);
        discount.setDiscountIsActive(request.discountIsActive() == null || request.discountIsActive());
        discount.setDiscountAppliesTo(request.discountAppliesTo() == null ? DiscountAppliesTo.all : request.discountAppliesTo());
        discount.setDiscountProductIds(request.discountProductIds() == null ? new ArrayList<>() : new ArrayList<>(request.discountProductIds()));
        return discountRepository.save(discount);
    }

    public List<Spu> getAllDiscountCodesWithProduct(String discountCode, String discountShopId) {
        Discount foundDiscount = discountRepository.findByDiscountCodeAndDiscountShopId(discountCode, discountShopId)
                .filter(Discount::getDiscountIsActive)
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "Discount not existed"));

        List<Spu> shopProducts = spuRepository.findByShopBusinessIdAndStatusAndIsMarketableTrueAndIsActiveTrueOrderByCreatedAtDesc(
                discountShopId, 1, PageRequest.of(0, 50)
        );
        if (DiscountAppliesTo.specific.equals(foundDiscount.getDiscountAppliesTo())) {
            return shopProducts.stream()
                    .filter(product -> foundDiscount.getDiscountProductIds().contains(product.getId()))
                    .toList();
        }
        return shopProducts;
    }

    public List<Discount> getAllDiscountCodesByShop(int limit, int page, String discountShopId) {
        int resolvedLimit = limit <= 0 ? 10 : limit;
        int resolvedPage = page <= 0 ? 0 : page - 1;
        return discountRepository.findByDiscountShopIdAndDiscountIsActiveTrueOrderByCreatedAtAsc(discountShopId, PageRequest.of(resolvedPage, resolvedLimit));
    }

    public Map<String, Object> getDiscountAmount(DiscountDtos.AmountDiscountRequest request) {
        Discount foundDiscount = discountRepository.findByDiscountCodeAndDiscountShopId(request.discountCode(), request.discountShopId())
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "Discount does not exist"));

        if (!Boolean.TRUE.equals(foundDiscount.getDiscountIsActive())) {
            throw new ResponseStatusException(HttpStatus.NOT_FOUND, "Discount is expired");
        }
        if (foundDiscount.getDiscountMaxUses() != null && foundDiscount.getDiscountMaxUses() <= foundDiscount.getDiscountUsesCount()) {
            throw new ResponseStatusException(HttpStatus.NOT_FOUND, "Discount is out");
        }
        LocalDateTime now = LocalDateTime.now();
        if (now.isBefore(foundDiscount.getDiscountStartDates()) || now.isAfter(foundDiscount.getDiscountEndDates())) {
            throw new ResponseStatusException(HttpStatus.NOT_FOUND, "Discount code had expired");
        }

        double totalOrder = request.discountProducts().stream()
                .mapToDouble(product -> product.quantity() * product.price())
                .sum();
        if (foundDiscount.getDiscountMinOrderValue() > 0 && totalOrder < foundDiscount.getDiscountMinOrderValue()) {
            throw new ResponseStatusException(HttpStatus.NOT_FOUND, "Discount requires a minimum order of " + foundDiscount.getDiscountMinOrderValue());
        }
        if (foundDiscount.getDiscountMaxUsesPerUser() > 0 && foundDiscount.getDiscountUsersUsed().contains(request.discountUserId())) {
            throw new ResponseStatusException(HttpStatus.BAD_REQUEST, "This user already used this discount");
        }
        if ("percentage".equals(foundDiscount.getDiscountType()) && foundDiscount.getDiscountValue() > 100) {
            throw new ResponseStatusException(HttpStatus.BAD_REQUEST, "Discount value can not surpass 100%");
        }

        double amount = "fixed_amount".equals(foundDiscount.getDiscountType())
                ? foundDiscount.getDiscountValue()
                : totalOrder * (foundDiscount.getDiscountValue() / 100);
        return Map.of(
                "totalOrder", totalOrder,
                "discount", amount,
                "totalPrice", Math.max(totalOrder - amount, 0)
        );
    }

    @Transactional
    public Map<String, Object> deleteDiscountCode(String discountShopId, String discountCode) {
        discountRepository.deleteByDiscountCodeAndDiscountShopId(discountCode, discountShopId);
        return Map.of("deleted", true);
    }

    private LocalDateTime parseDateTime(String value, String message) {
        String raw = requireText(value, message);
        return LocalDateTime.parse(raw.replace("Z", ""));
    }

    private String requireText(String value, String message) {
        if (value == null || value.isBlank()) {
            throw new ResponseStatusException(HttpStatus.BAD_REQUEST, message);
        }
        return value.trim();
    }

    private String defaultString(String value, String fallback) {
        return value == null || value.isBlank() ? fallback : value;
    }
}
