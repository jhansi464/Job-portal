package com.example.job_portal.repository;

import com.example.job_portal.entity.Application;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;
import java.util.Optional;

public interface ApplicationRepository
        extends JpaRepository<Application,Long> {
    Optional<Application> findByUserIdAndJobId(
            Long userId,
            Long jobId
    );
    List<Application> findByUserId(Long userId);
    List<Application> findByJobId(Long jobId);
}
