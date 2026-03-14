package com.cjr.blog.dto.response;

import java.time.OffsetDateTime;
import java.util.List;

public record PostSummaryResponse(
        Long id,
        String title,
        String slug,
        String summary,
        OffsetDateTime publishedAt,
        String category,
        List<String> tags
) {
}
