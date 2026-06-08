package com.itechwx.shopee.ecommerce_domain.comment.model;

import com.fasterxml.jackson.annotation.JsonIgnore;
import com.itechwx.shopee.ecommerce_domain.comment.model.enums.CommentAuthorType;
import com.itechwx.shopee.ecommerce_domain.comment.model.enums.CommentStatus;
import com.itechwx.shopee.ecommerce_domain.comment.model.enums.CommentTargetType;
import com.itechwx.shopee.ecommerce_domain.comment.model.enums.CommentType;
import com.itechwx.shopee.ecommerce_domain.common.model.Account;
import com.itechwx.shopee.ecommerce_domain.common.model.BaseEntity;
import com.itechwx.shopee.ecommerce_domain.product.model.Spu;
import jakarta.persistence.*;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Getter
@Setter
@NoArgsConstructor
@Entity
@Table(name = "comments")
public class Comment extends BaseEntity {

    @Column(nullable = false, columnDefinition = "TEXT")
    private String content;

    @Enumerated(EnumType.STRING)
    @Column(name = "content_type")
    private CommentType contentType = CommentType.TEXT;

    @Enumerated(EnumType.STRING)
    @Column(name = "target_type")
    private CommentTargetType targetType = CommentTargetType.PRODUCT;

    @Column(name = "target_id")
    private String targetId;

    @Column(name = "author_id")
    private String authorId;

    @Enumerated(EnumType.STRING)
    @Column(name = "author_type")
    private CommentAuthorType authorType = CommentAuthorType.USER;

    @Column(name = "thread_id")
    private String threadId;

    @Enumerated(EnumType.STRING)
    private CommentStatus status = CommentStatus.PUBLISHED;

    @Column(name = "is_deleted")
    private Boolean deleted = false;

    @Column(name = "is_pinned")
    private Boolean pinned = false;

    @Column(name = "is_edited")
    private Boolean edited = false;

    @Column(name = "edited_at")
    private Long editedAt;

    @Column(name = "likes_count")
    private Integer likesCount = 0;

    @Column(name = "dislikes_count")
    private Integer dislikesCount = 0;

    @Column(name = "replies_count")
    private Integer repliesCount = 0;

    @Column(name = "ip_address")
    private String ipAddress = "127.0.0.1";

    @Column(name = "user_agent")
    private String userAgent;

    @Column(name = "spu_id")
    private String spuId;

    @JsonIgnore
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "author_id", insertable = false, updatable = false)
    private Account author;

    @JsonIgnore
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "spu_id", insertable = false, updatable = false)
    private Spu spu;
}
