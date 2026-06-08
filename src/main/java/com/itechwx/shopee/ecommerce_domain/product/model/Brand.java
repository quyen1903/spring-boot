package com.itechwx.shopee.ecommerce_domain.product.model;

import com.fasterxml.jackson.annotation.JsonIgnore;
import com.itechwx.shopee.ecommerce_domain.common.model.BaseEntity;
import jakarta.persistence.*;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.util.ArrayList;
import java.util.List;

@Getter
@Setter
@NoArgsConstructor
@Entity
@Table(name = "brands")
public class Brand extends BaseEntity {

    @Column(name = "name", length = 100, unique = true, nullable = false)
    private String name;

    @Column(name = "image", length = 1000)
    private String image = "";

    @Column(name = "initial", length = 1)
    private String initial = "";

    @Column(name = "sort")
    private Integer sort = 10;

    @JsonIgnore
    @OneToMany(mappedBy = "brand", fetch = FetchType.LAZY)
    private List<Spu> spu = new ArrayList<>();

}
