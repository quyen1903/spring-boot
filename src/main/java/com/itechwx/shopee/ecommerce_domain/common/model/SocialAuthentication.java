package com.itechwx.shopee.ecommerce_domain.common.model;

import jakarta.persistence.Column;
import jakarta.persistence.Id;

import java.util.UUID;

public class SocialAuthentication {

    @Id
    private String id = UUID.randomUUID().toString();

}
