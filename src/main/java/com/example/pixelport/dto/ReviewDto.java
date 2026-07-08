package com.example.pixelport.dto;

public class ReviewDto {

    private Long assetId;
    private String comment;
    private String decision;
    private Long reviewerId;

    public Long getAssetId() { return assetId; }
    public void setAssetId(Long assetId) { this.assetId = assetId; }

    public String getComment() { return comment; }
    public void setComment(String comment) { this.comment = comment; }

    public String getDecision() { return decision; }
    public void setDecision(String decision) { this.decision = decision; }

    public Long getReviewerId() { return reviewerId; }
    public void setReviewerId(Long reviewerId) { this.reviewerId = reviewerId; }

}
