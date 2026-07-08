package com.example.pixelport.entity;

import jakarta.persistence.*;
import java.time.LocalDateTime;

@Entity
@Table(name = "asset_reviews")
public class AssetReview {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "asset_id")
    private BrandAsset asset;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "reviewer_id")
    private SystemUser reviewer;

    @Column(columnDefinition = "TEXT")
    private String comment;

    @Column(nullable = false)
    private String decision;

    @Column(name = "created_at")
    private LocalDateTime createdAt = LocalDateTime.now();

    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }

    public BrandAsset getAsset() { return asset; }
    public void setAsset(BrandAsset asset) { this.asset = asset; }

    public SystemUser getReviewer() { return reviewer; }
    public void setReviewer(SystemUser reviewer) { this.reviewer = reviewer; }

    public String getComment() { return comment; }
    public void setComment(String comment) { this.comment = comment; }

    public String getDecision() { return decision; }
    public void setDecision(String decision) { this.decision = decision; }

    public LocalDateTime getCreatedAt() { return createdAt; }
    public void setCreatedAt(LocalDateTime createdAt) { this.createdAt = createdAt; }

}
