package com.itechwx.shopee.ecommerce_web.controller.product;

import com.itechwx.shopee.ecommerce_application.product.dto.ProductDtos;
import com.itechwx.shopee.ecommerce_application.product.service.ProductApplicationService;
import com.itechwx.shopee.ecommerce_domain.product.model.Category;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Map;

@RestController
@RequiredArgsConstructor
@RequestMapping("/category")
public class CategoryController {

    private final ProductApplicationService productApplicationService;

    @PostMapping
    public Category create(@RequestBody ProductDtos.CreateCategoryRequest body) {
        return productApplicationService.createCategory(body);
    }

    @GetMapping
    public List<Category> findAll() {
        return productApplicationService.findCategories();
    }

    @GetMapping("/{id}")
    public Category findOne(@PathVariable String id) {
        return productApplicationService.findCategory(id);
    }

    @PatchMapping("/{id}")
    public Category update(@PathVariable String id, @RequestBody ProductDtos.CreateCategoryRequest body) {
        return productApplicationService.updateCategory(id, body);
    }

    @DeleteMapping("/{id}")
    public Map<String, Object> remove(@PathVariable String id) {
        productApplicationService.removeCategory(id);
        return Map.of("deleted", true);
    }
}
