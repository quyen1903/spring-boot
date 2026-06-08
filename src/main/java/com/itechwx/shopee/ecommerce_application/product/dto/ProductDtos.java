package com.itechwx.shopee.ecommerce_application.product.dto;

import java.util.List;

public final class ProductDtos {

    private ProductDtos() {
    }

    public record CreateSpuRequest(
            String name,
            String intro,
            String brandId,
            String categoryId,
            List<String> images,
            String afterSalesService,
            String content,
            String attributeList,
            Boolean isMarketable,
            Integer status
    ) {
    }

    public record CreateSkuRequest(
            String name,
            Integer price,
            Integer stock,
            String image,
            List<String> images,
            String brandName,
            String attributes,
            Integer status
    ) {
    }

    public record CreateProductRequest(CreateSpuRequest spu, CreateSkuRequest sku) {
    }

    public record CreateBrandRequest(String name, String image, String initial, Integer sort) {
    }

    public record CreateCategoryRequest(String name, Integer sort) {
    }
}
