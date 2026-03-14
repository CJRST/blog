package com.cjr.blog.service;

import com.cjr.blog.dto.request.PostUpsertRequest;
import com.cjr.blog.dto.response.PostDetailResponse;
import com.cjr.blog.dto.response.PostSummaryResponse;
import org.springframework.data.domain.Page;

public interface PostService {
    Page<PostSummaryResponse> listPublished(int page, int size);

    PostDetailResponse getPublishedBySlug(String slug);

    Page<PostSummaryResponse> listAll(int page, int size);

    PostDetailResponse create(PostUpsertRequest request);

    PostDetailResponse update(Long id, PostUpsertRequest request);

    void delete(Long id);
}
