package com.cjr.blog.domain.repository;

import com.cjr.blog.domain.entity.Post;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

public interface PostRepository extends JpaRepository<Post, Long> {
    Optional<Post> findBySlugAndPublishedTrue(String slug);

    Optional<Post> findBySlug(String slug);

    Page<Post> findByPublishedTrueOrderByPublishedAtDesc(Pageable pageable);
}
