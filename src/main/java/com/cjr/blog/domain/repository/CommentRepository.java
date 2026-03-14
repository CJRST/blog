package com.cjr.blog.domain.repository;

import com.cjr.blog.domain.entity.Comment;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface CommentRepository extends JpaRepository<Comment, Long> {
    List<Comment> findByPostIdAndApprovedTrueOrderByCreatedAtAsc(Long postId);

    List<Comment> findByApprovedFalseOrderByCreatedAtDesc();
}
