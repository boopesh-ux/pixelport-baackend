package com.example.pixelport.repository;

import com.example.pixelport.entity.BrandAsset;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface BrandAssetRepository extends JpaRepository<BrandAsset, Long> {

    List<BrandAsset> findByProjectId(Long projectId);

    List<BrandAsset> findByProjectIdAndStatus(Long projectId, String status);

    void deleteByProjectId(Long projectId);

}
