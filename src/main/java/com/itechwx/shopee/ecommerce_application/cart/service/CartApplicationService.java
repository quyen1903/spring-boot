package com.itechwx.shopee.ecommerce_application.cart.service;

import com.itechwx.shopee.ecommerce_application.cart.dto.CartDtos;
import com.itechwx.shopee.ecommerce_domain.cart.model.Cart;
import com.itechwx.shopee.ecommerce_domain.cart.model.CartProduct;
import com.itechwx.shopee.ecommerce_domain.cart.repository.CartProductRepository;
import com.itechwx.shopee.ecommerce_domain.cart.repository.CartRepository;
import jakarta.transaction.Transactional;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;

import java.util.List;

@Service
@RequiredArgsConstructor
public class CartApplicationService {

    private final CartRepository cartRepository;
    private final CartProductRepository cartProductRepository;

    @Transactional
    public CartProduct addToCart(CartDtos.CreateCartRequest request) {
        String userId = requireText(request.userId(), "userId is required");
        CartDtos.ProductLineRequest product = request.product();
        if (product == null) {
            throw new ResponseStatusException(HttpStatus.BAD_REQUEST, "product is required");
        }

        Cart cart = cartRepository.findByUserId(userId).orElseGet(() -> {
            Cart newCart = new Cart();
            newCart.setUserId(userId);
            return cartRepository.save(newCart);
        });

        CartProduct cartProduct = cartProductRepository.findByCartIdAndProductId(cart.getId(), product.productId())
                .orElseGet(CartProduct::new);
        boolean isNew = cartProduct.getId() == null;
        cartProduct.setCartId(cart.getId());
        cartProduct.setProductId(requireText(product.productId(), "productId is required"));
        cartProduct.setShopId(requireText(product.shopId(), "shopId is required"));
        cartProduct.setQuantity(product.quantity() == null ? 1 : product.quantity());
        cartProduct.setName(product.name());
        cartProduct.setPrice(product.price() == null ? 0.0 : product.price());
        cartProduct.setIsActive(true);
        CartProduct saved = cartProductRepository.save(cartProduct);

        if (isNew) {
            cart.setCountProduct(cart.getCountProduct() + 1);
            cartRepository.save(cart);
        }
        return saved;
    }

    @Transactional
    public void update(CartDtos.UpdateCartRequest request) {
        Cart cart = cartRepository.findByUserId(requireText(request.userId(), "userId is required"))
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "Cart not found for user"));

        for (CartDtos.ShopOrderRequest shopOrder : request.shopOrderIds()) {
            for (CartDtos.ProductLineRequest product : shopOrder.itemProducts()) {
                CartProduct cartProduct = cartProductRepository.findByCartIdAndProductId(cart.getId(), product.productId())
                        .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "Product not found in cart"));
                int oldQuantity = product.oldQuantity() == null ? 0 : product.oldQuantity();
                int newQuantity = cartProduct.getQuantity() + (product.quantity() - oldQuantity);
                if (newQuantity <= 0) {
                    cartProductRepository.delete(cartProduct);
                    cart.setCountProduct(Math.max(0, cart.getCountProduct() - 1));
                } else {
                    cartProduct.setQuantity(newQuantity);
                    cartProductRepository.save(cartProduct);
                }
            }
        }
        cartRepository.save(cart);
    }

    @Transactional
    public Cart deleteUserCart(String userId, String productId) {
        Cart cart = cartRepository.findByUserId(requireText(userId, "userId is required"))
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "Cart not found for user"));
        CartProduct product = cartProductRepository.findByCartIdAndProductId(cart.getId(), productId)
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "Product not found in cart"));
        cartProductRepository.delete(product);
        cart.setCountProduct(Math.max(0, cart.getCountProduct() - 1));
        return cartRepository.save(cart);
    }

    public List<CartProduct> getListUserCart(String userId) {
        Cart cart = cartRepository.findByUserId(requireText(userId, "userId is required"))
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "Cart not found for user"));
        return cartProductRepository.findByCartId(cart.getId());
    }

    @Transactional
    public void clearCart(String cartId) {
        cartProductRepository.deleteByCartId(cartId);
        cartRepository.findById(cartId).ifPresent(cart -> {
            cart.setCountProduct(0);
            cartRepository.save(cart);
        });
    }

    private String requireText(String value, String message) {
        if (value == null || value.isBlank()) {
            throw new ResponseStatusException(HttpStatus.BAD_REQUEST, message);
        }
        return value.trim();
    }
}
