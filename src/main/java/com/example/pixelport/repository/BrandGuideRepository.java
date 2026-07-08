package com.example.pixelport.repository;

import com.example.pixelport.entity.BrandGuide;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

public interface BrandGuideRepository extends JpaRepository<BrandGuide, Long> {

    Optional<BrandGuide> findByProjectId(Long projectId);

    void deleteByProjectId(Long projectId);

}
