package com.itechwx.shopee.ecommerce_domain.product.model;

import com.fasterxml.jackson.annotation.JsonIgnore;
import jakarta.persistence.*;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Getter
@Setter
@NoArgsConstructor
@Entity
@Table(name = "category_closure")
public class CategoryClosureTable {

    @EmbeddedId
    private CategoryClosureTableId id = new CategoryClosureTableId();

    @JsonIgnore
    @ManyToOne(fetch = FetchType.LAZY)
    @MapsId("ancestorId")
    @JoinColumn(name = "ancestor_id")
    private Category ancestor;

    @JsonIgnore
    @ManyToOne(fetch = FetchType.LAZY)
    @MapsId("descendantId")
    @JoinColumn(name = "descendant_id")
    private Category descendant;

    @Column(name = "depth")
    private Integer depth;

    @Column(name = "is_active", nullable = false)
    private Boolean isActive = true;

    @Column(name = "created_at", nullable = false)
    private Long createdAt = System.currentTimeMillis();

    @Column(name = "updated_at", nullable = false)
    private Long updatedAt = System.currentTimeMillis();

}
