package com.cjr.blog.dto.response;

import java.time.OffsetDateTime;
import java.util.List;

public record PostDetailResponse(
        Long id,
        String title,
        String slug,
        String markdownContent,
        String renderedContent,
        String summary,
        OffsetDateTime publishedAt,
        long viewCount,
        String category,
        List<String> tags
) {
}
