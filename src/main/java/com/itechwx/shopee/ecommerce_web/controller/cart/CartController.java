package com.itechwx.shopee.ecommerce_web.controller.cart;

import com.itechwx.shopee.ecommerce_application.cart.dto.CartDtos;
import com.itechwx.shopee.ecommerce_application.cart.service.CartApplicationService;
import com.itechwx.shopee.ecommerce_domain.cart.model.Cart;
import com.itechwx.shopee.ecommerce_domain.cart.model.CartProduct;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequiredArgsConstructor
@RequestMapping("/cart")
public class CartController {

    private final CartApplicationService cartApplicationService;

    @PostMapping
    public CartProduct addToCart(@RequestBody CartDtos.CreateCartRequest body) {
        return cartApplicationService.addToCart(body);
    }

    @PostMapping("/update")
    public void update(@RequestBody CartDtos.UpdateCartRequest body) {
        cartApplicationService.update(body);
    }

    @DeleteMapping
    public Cart delete(@RequestBody CartDtos.DeleteCartProductRequest body) {
        return cartApplicationService.deleteUserCart(body.userId(), body.productId());
    }

    @GetMapping
    public List<CartProduct> listToCart(@RequestParam String userId) {
        return cartApplicationService.getListUserCart(userId);
    }
}
