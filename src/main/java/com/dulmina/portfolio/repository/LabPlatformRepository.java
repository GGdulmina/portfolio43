package com.dulmina.portfolio.repository;

import com.dulmina.portfolio.model.LabPlatform;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface LabPlatformRepository extends JpaRepository<LabPlatform, Long> {
}
