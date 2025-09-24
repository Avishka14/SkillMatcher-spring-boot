package com.skillmatcher.repository;

import com.skillmatcher.entity.Application;
import com.skillmatcher.entity.ApplicationStatus;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;

public interface ApplicationRepository extends JpaRepository<Application, Long> {
    List<Application> findByJobId(Long jobId);
    List<Application> findByStatus(ApplicationStatus status);
}
