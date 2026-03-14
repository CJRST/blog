package com.cjr.blog.service.impl;

import com.cjr.blog.config.StorageProperties;
import com.cjr.blog.dto.response.UploadResponse;
import com.cjr.blog.domain.entity.UploadAsset;
import com.cjr.blog.domain.repository.UploadAssetRepository;
import com.cjr.blog.service.UploadService;
import io.minio.*;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.multipart.MultipartFile;

import java.io.InputStream;
import java.util.UUID;

@Service
public class MinioUploadService implements UploadService {

    private final MinioClient minioClient;
    private final StorageProperties storageProperties;
    private final UploadAssetRepository uploadAssetRepository;

    public MinioUploadService(MinioClient minioClient,
                              StorageProperties storageProperties,
                              UploadAssetRepository uploadAssetRepository) {
        this.minioClient = minioClient;
        this.storageProperties = storageProperties;
        this.uploadAssetRepository = uploadAssetRepository;
    }

    @Override
    @Transactional
    public UploadResponse upload(MultipartFile file) {
        try {
            String bucket = storageProperties.bucket();
            boolean exists = minioClient.bucketExists(BucketExistsArgs.builder().bucket(bucket).build());
            if (!exists) {
                minioClient.makeBucket(MakeBucketArgs.builder().bucket(bucket).build());
            }

            String objectKey = UUID.randomUUID() + "-" + file.getOriginalFilename();
            try (InputStream stream = file.getInputStream()) {
                minioClient.putObject(
                        PutObjectArgs.builder()
                                .bucket(bucket)
                                .object(objectKey)
                                .stream(stream, file.getSize(), -1)
                                .contentType(file.getContentType())
                                .build()
                );
            }

            String base = storageProperties.publicBaseUrl();
            if (base == null || base.isBlank()) {
                base = storageProperties.endpoint();
            }
            String url = base + "/" + bucket + "/" + objectKey;

            UploadAsset asset = new UploadAsset();
            asset.setObjectKey(objectKey);
            asset.setUrl(url);
            asset.setContentType(file.getContentType());
            asset.setSize(file.getSize());
            UploadAsset saved = uploadAssetRepository.save(asset);

            return new UploadResponse(saved.getId(), saved.getObjectKey(), saved.getUrl(), saved.getContentType(), saved.getSize());
        } catch (Exception ex) {
            throw new IllegalStateException("Upload failed", ex);
        }
    }
}
