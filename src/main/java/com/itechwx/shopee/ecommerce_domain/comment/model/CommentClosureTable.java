package com.itechwx.shopee.ecommerce_domain.comment.model;

import jakarta.persistence.Column;
import jakarta.persistence.EmbeddedId;
import jakarta.persistence.Entity;
import jakarta.persistence.Table;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Getter
@Setter
@NoArgsConstructor
@Entity
@Table(name = "comment_closure")
public class CommentClosureTable {

    @EmbeddedId
    private CommentClosureTableId id = new CommentClosureTableId();

    @Column(name = "depth")
    private Integer depth;
}
