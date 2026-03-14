package com.cjr.blog.dto.request;

import jakarta.validation.constraints.*;

import java.util.Set;

public record PostUpsertRequest(
        @NotBlank @Size(max = 255) String title,
        @NotBlank @Size(max = 128) String slug,
        @NotBlank String markdownContent,
        @Size(max = 500) String summary,
        @NotNull Boolean published,
        Long categoryId,
        Set<Long> tagIds
) {
}
