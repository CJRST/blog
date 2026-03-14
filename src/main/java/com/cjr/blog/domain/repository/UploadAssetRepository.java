package com.cjr.blog.domain.repository;

import com.cjr.blog.domain.entity.UploadAsset;
import org.springframework.data.jpa.repository.JpaRepository;

public interface UploadAssetRepository extends JpaRepository<UploadAsset, Long> {
}
