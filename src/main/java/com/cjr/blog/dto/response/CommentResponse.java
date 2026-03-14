package com.cjr.blog.dto.response;

import java.time.OffsetDateTime;

public record CommentResponse(
        Long id,
        Long postId,
        String authorName,
        String content,
        boolean approved,
        OffsetDateTime createdAt
) {
}
