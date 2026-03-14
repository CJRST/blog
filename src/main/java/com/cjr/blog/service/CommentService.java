package com.cjr.blog.service;

import com.cjr.blog.dto.request.CommentCreateRequest;
import com.cjr.blog.dto.response.CommentResponse;

import java.util.List;

public interface CommentService {
    CommentResponse create(CommentCreateRequest request);

    List<CommentResponse> listApprovedByPost(Long postId);

    List<CommentResponse> listPending();

    CommentResponse approve(Long id, boolean approved);
}
