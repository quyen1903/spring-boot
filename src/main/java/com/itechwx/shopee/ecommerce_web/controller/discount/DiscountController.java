package com.itechwx.shopee.ecommerce_web.controller.discount;

import com.itechwx.shopee.ecommerce_application.discount.dto.DiscountDtos;
import com.itechwx.shopee.ecommerce_application.discount.service.DiscountApplicationService;
import com.itechwx.shopee.ecommerce_domain.discount.model.Discount;
import com.itechwx.shopee.ecommerce_domain.product.model.Spu;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Map;

@RestController
@RequiredArgsConstructor
@RequestMapping("/discount")
public class DiscountController {

    private final DiscountApplicationService discountApplicationService;

    @PostMapping
    public Discount createDiscountCode(
            @RequestBody DiscountDtos.CreateDiscountRequest body,
            @RequestHeader(name = "X-Account-Id", required = false) String shopIdHeader,
            @RequestParam(name = "shopId", required = false) String shopIdQuery
    ) {
        return discountApplicationService.createDiscountCode(body, resolveShopId(shopIdHeader, shopIdQuery));
    }

    @GetMapping("/list_product_code")
    public List<Spu> getAllDiscountCodesWithProducts(
            @RequestParam String shopId,
            @RequestParam(name = "code") String code
    ) {
        return discountApplicationService.getAllDiscountCodesWithProduct(code, shopId);
    }

    @GetMapping
    public List<Discount> getAllDiscountCodes(
            @RequestHeader(name = "X-Account-Id", required = false) String shopIdHeader,
            @RequestParam(name = "shopId", required = false) String shopIdQuery,
            @RequestParam(defaultValue = "10") int limit,
            @RequestParam(defaultValue = "1") int page
    ) {
        return discountApplicationService.getAllDiscountCodesByShop(limit, page, resolveShopId(shopIdHeader, shopIdQuery));
    }

    @PostMapping("/amount")
    public Map<String, Object> getDiscountAmount(@RequestBody DiscountDtos.AmountDiscountRequest body) {
        return discountApplicationService.getDiscountAmount(body);
    }

    @DeleteMapping
    public Map<String, Object> deleteDiscountCode(@RequestBody DiscountDtos.DeleteDiscountRequest body) {
        return discountApplicationService.deleteDiscountCode(body.discountShopId(), body.discountCode());
    }

    private String resolveShopId(String header, String query) {
        return header != null && !header.isBlank() ? header : query;
    }
}
