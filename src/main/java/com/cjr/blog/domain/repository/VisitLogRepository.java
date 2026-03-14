package com.cjr.blog.domain.repository;

import com.cjr.blog.domain.entity.VisitLog;
import org.springframework.data.jpa.repository.JpaRepository;

public interface VisitLogRepository extends JpaRepository<VisitLog, Long> {
}
