package com.cjr.blog.dto.request;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;

public record CommentCreateRequest(
        @NotNull Long postId,
        @NotBlank @Size(max = 64) String authorName,
        @NotBlank @Email @Size(max = 128) String authorEmail,
        @NotBlank @Size(max = 2000) String content
) {
}
