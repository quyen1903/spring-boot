package com.itechwx.shopee.ecommerce_web.controller.auth;

import com.itechwx.shopee.ecommerce_application.security.dto.AuthDtos;
import com.itechwx.shopee.ecommerce_application.security.service.AuthApplicationService;
import com.itechwx.shopee.ecommerce_domain.common.model.enums.AccountType;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

import java.util.Map;

@RestController
@RequiredArgsConstructor
@RequestMapping("/auth/shop")
public class ShopAuthController {

    private final AuthApplicationService authApplicationService;

    @PostMapping("/login")
    public AuthDtos.AuthResponse loginShop(@RequestBody AuthDtos.LoginRequest body) {
        return authApplicationService.login(body, AccountType.SHOP);
    }

    @PostMapping("/logout")
    public Map<String, Object> logoutShop(
            @RequestHeader(name = "X-Refresh-Token", required = false) String refreshHeader,
            @RequestBody(required = false) Map<String, String> body
    ) {
        return authApplicationService.logout(resolveRefreshToken(refreshHeader, body));
    }

    @PostMapping("/handlerRefreshToken")
    public AuthDtos.AuthResponse handleRefreshToken(@RequestBody AuthDtos.RefreshRequest body) {
        return authApplicationService.refresh(body);
    }

    @PostMapping("/register")
    public AuthDtos.AuthResponse registerShop(@RequestBody AuthDtos.RegisterShopRequest body) {
        return authApplicationService.registerShop(body);
    }

    private String resolveRefreshToken(String refreshHeader, Map<String, String> body) {
        if (refreshHeader != null && !refreshHeader.isBlank()) {
            return refreshHeader;
        }
        return body == null ? null : body.get("refreshToken");
    }
}
