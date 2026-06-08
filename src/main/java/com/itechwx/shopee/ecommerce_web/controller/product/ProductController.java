package com.itechwx.shopee.ecommerce_web.controller.product;

import com.itechwx.shopee.ecommerce_application.product.dto.ProductDtos;
import com.itechwx.shopee.ecommerce_application.product.service.ProductApplicationService;
import com.itechwx.shopee.ecommerce_domain.product.model.Brand;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Map;

@RestController
@RequiredArgsConstructor
@RequestMapping("/product")
public class ProductController {

    private final ProductApplicationService productApplicationService;

    @PostMapping("/create_product")
    public Map<String, Object> createProduct(
            @RequestBody ProductDtos.CreateProductRequest body,
            @RequestHeader(name = "X-Account-Id", required = false) String shopBusinessIdHeader,
            @RequestParam(name = "shopBusinessId", required = false) String shopBusinessIdQuery
    ) {
        return productApplicationService.createProduct(body, resolveShopId(shopBusinessIdHeader, shopBusinessIdQuery));
    }

    @PostMapping("/create_brand")
    public Brand createBrand(@RequestBody ProductDtos.CreateBrandRequest body) {
        return productApplicationService.createBrand(body);
    }

    @PatchMapping("/{productId}")
    public Map<String, Object> updateProduct(
            @PathVariable String productId,
            @RequestBody Map<String, Object> body,
            @RequestHeader(name = "X-Account-Id", required = false) String shopBusinessIdHeader,
            @RequestParam(name = "shopBusinessId", required = false) String shopBusinessIdQuery
    ) {
        return productApplicationService.updateProduct(productId, resolveShopId(shopBusinessIdHeader, shopBusinessIdQuery), body);
    }

    @PostMapping("/publish/{id}")
    public Map<String, Object> publishProduct(
            @PathVariable String id,
            @RequestHeader(name = "X-Account-Id", required = false) String shopBusinessIdHeader,
            @RequestParam(name = "shopBusinessId", required = false) String shopBusinessIdQuery
    ) {
        return productApplicationService.publishProduct(id, resolveShopId(shopBusinessIdHeader, shopBusinessIdQuery), true);
    }

    @PostMapping("/unpublish/{id}")
    public Map<String, Object> unpublishProduct(
            @PathVariable String id,
            @RequestHeader(name = "X-Account-Id", required = false) String shopBusinessIdHeader,
            @RequestParam(name = "shopBusinessId", required = false) String shopBusinessIdQuery
    ) {
        return productApplicationService.publishProduct(id, resolveShopId(shopBusinessIdHeader, shopBusinessIdQuery), false);
    }

    @GetMapping("/drafts/all")
    public List<Map<String, Object>> getAllDraftForShop(
            @RequestHeader(name = "X-Account-Id", required = false) String shopBusinessIdHeader,
            @RequestParam(name = "shopBusinessId", required = false) String shopBusinessIdQuery,
            @RequestParam(defaultValue = "0") int skip,
            @RequestParam(defaultValue = "10") int take
    ) {
        return productApplicationService.findAllDraftsForShop(resolveShopId(shopBusinessIdHeader, shopBusinessIdQuery), skip, take);
    }

    @GetMapping("/published/all")
    public List<Map<String, Object>> getAllPublishForShop(
            @RequestHeader(name = "X-Account-Id", required = false) String shopBusinessIdHeader,
            @RequestParam(name = "shopBusinessId", required = false) String shopBusinessIdQuery,
            @RequestParam(defaultValue = "0") int skip,
            @RequestParam(defaultValue = "10") int take
    ) {
        return productApplicationService.findAllPublishForShop(resolveShopId(shopBusinessIdHeader, shopBusinessIdQuery), skip, take);
    }

    @GetMapping("/search/{keySearch}")
    public List<Map<String, Object>> getListSearchProduct(@PathVariable String keySearch) {
        return productApplicationService.search(keySearch);
    }

    @GetMapping("/all")
    public List<Map<String, Object>> findAllProducts(
            @RequestParam(defaultValue = "0") int skip,
            @RequestParam(defaultValue = "50") int take,
            @RequestParam(required = false) Boolean isPublished
    ) {
        return productApplicationService.findAllProducts(skip, take, isPublished);
    }

    @GetMapping("/productById/{productId}")
    public Map<String, Object> findProduct(@PathVariable String productId) {
        return productApplicationService.findUniqueProduct(productId);
    }

    @GetMapping("/productByName/{name}")
    public List<Map<String, Object>> findProductByName(@PathVariable String name) {
        return productApplicationService.findProductByName(name);
    }

    private String resolveShopId(String header, String query) {
        return header != null && !header.isBlank() ? header : query;
    }
}
