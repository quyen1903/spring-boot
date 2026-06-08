package com.itechwx.shopee.ecommerce_web.controller.shop;

import com.itechwx.shopee.ecommerce_domain.common.model.ShopBusiness;
import com.itechwx.shopee.ecommerce_domain.common.repository.ShopBusinessRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequiredArgsConstructor
@RequestMapping("/shop")
public class ShopController {

    private final ShopBusinessRepository shopBusinessRepository;

    @GetMapping
    public List<ShopBusiness> findAll() {
        return shopBusinessRepository.findAll();
    }

    @GetMapping("/{id}")
    public ShopBusiness findOne(@PathVariable String id) {
        return shopBusinessRepository.findById(id).orElseThrow();
    }
}
