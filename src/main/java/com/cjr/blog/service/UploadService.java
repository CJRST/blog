package com.cjr.blog.service;

import com.cjr.blog.dto.response.UploadResponse;
import org.springframework.web.multipart.MultipartFile;

public interface UploadService {
    UploadResponse upload(MultipartFile file);
}
