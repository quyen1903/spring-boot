package com.itechwx.shopee.ecommerce_web.controller.user;

import com.itechwx.shopee.ecommerce_application.security.dto.AuthDtos;
import com.itechwx.shopee.ecommerce_application.security.service.AuthApplicationService;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

@RestController
@RequiredArgsConstructor
@RequestMapping("/user")
public class UserController {

    private final AuthApplicationService authApplicationService;

    @PostMapping("/registerManual")
    public AuthDtos.AuthResponse registerUser(@RequestBody AuthDtos.RegisterUserRequest body) {
        return authApplicationService.registerUser(body);
    }
}
