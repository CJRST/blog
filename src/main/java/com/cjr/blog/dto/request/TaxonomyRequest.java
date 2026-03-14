package com.cjr.blog.dto.request;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;

public record TaxonomyRequest(
        @NotBlank @Size(max = 64) String name,
        @NotBlank @Size(max = 64) String slug
) {
}
