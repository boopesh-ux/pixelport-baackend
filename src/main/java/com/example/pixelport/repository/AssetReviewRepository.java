package com.example.pixelport.repository;

import com.example.pixelport.entity.AssetReview;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface AssetReviewRepository extends JpaRepository<AssetReview, Long> {

    List<AssetReview> findByAssetIdOrderByCreatedAtDesc(Long assetId);

}
