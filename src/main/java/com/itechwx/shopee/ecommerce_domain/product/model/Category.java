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
@Table(name = "categories")
public class Category extends BaseEntity {

    @Column(name = "name", length = 50)
    private String name;

    @Column(name = "sort")
    private Integer sort;

    @JsonIgnore
    @OneToMany(mappedBy = "ancestor", cascade = CascadeType.ALL, orphanRemoval = true)
    private List<CategoryClosureTable> ancestors = new ArrayList<>();

    @JsonIgnore
    @OneToMany(mappedBy = "descendant", cascade = CascadeType.ALL, orphanRemoval = true)
    private List<CategoryClosureTable> descendants = new ArrayList<>();

    @JsonIgnore
    @OneToMany(mappedBy = "category", fetch = FetchType.LAZY)
    private List<Spu> spu = new ArrayList<>();
}
