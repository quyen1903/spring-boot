package com.itechwx.shopee.ecommerce_domain.comment.repository;

import com.itechwx.shopee.ecommerce_domain.comment.model.Comment;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface CommentRepository extends JpaRepository<Comment, String> {
    List<Comment> findBySpuIdAndIsActiveTrueOrderByCreatedAtDesc(String spuId, Pageable pageable);
}
