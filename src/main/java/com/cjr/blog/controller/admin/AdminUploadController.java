package com.cjr.blog.controller.admin;

import com.cjr.blog.config.ApiPaths;
import com.cjr.blog.dto.response.UploadResponse;
import com.cjr.blog.service.UploadService;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;

@RestController
@RequestMapping(ApiPaths.INTERNAL_PREFIX + "/admin/upload")
public class AdminUploadController {

    private final UploadService uploadService;

    public AdminUploadController(UploadService uploadService) {
        this.uploadService = uploadService;
    }

    @PostMapping(consumes = "multipart/form-data")
    public UploadResponse upload(@RequestPart("file") MultipartFile file) {
        return uploadService.upload(file);
    }
}
