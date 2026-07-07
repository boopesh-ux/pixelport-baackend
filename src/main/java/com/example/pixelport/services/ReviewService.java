package com.example.pixelport.services;

import com.example.pixelport.dto.ReviewDto;
import com.example.pixelport.entity.*;
import com.example.pixelport.exception.ResourceNotFoundException;
import com.example.pixelport.repository.*;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDateTime;

@Service
public class ReviewService {

    @Autowired private AssetReviewRepository reviewRepository;
    @Autowired private BrandAssetRepository assetRepository;
    @Autowired private SystemUserRepository userRepository;

    @Transactional
    public void processReview(ReviewDto dto) {
        BrandAsset asset = assetRepository.findById(dto.getAssetId())
            .orElseThrow(() -> new ResourceNotFoundException(
                "Asset not found with id: " + dto.getAssetId()));

        if (!"PENDING".equals(asset.getStatus())) {
            throw new RuntimeException(
                "Asset cannot be reviewed --- current status: " + asset.getStatus());
        }

        AssetReview review = new AssetReview();
        review.setAsset(asset);
        review.setComment(dto.getComment());
        review.setDecision(dto.getDecision());
        review.setCreatedAt(LocalDateTime.now());
        if (dto.getReviewerId() != null) {
            userRepository.findById(dto.getReviewerId())
                .ifPresent(review::setReviewer);
        }
        reviewRepository.save(review);

        asset.setStatus(dto.getDecision());
        assetRepository.save(asset);
    }

}
