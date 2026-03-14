package com.cjr.blog.dto.response;

public record UploadResponse(
        Long id,
        String objectKey,
        String url,
        String contentType,
        long size
) {
}
