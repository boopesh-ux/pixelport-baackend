package com.example.pixelport.entity;

import jakarta.persistence.*;
import java.time.LocalDateTime;

@Entity
@Table(name = "brand_guides")
public class BrandGuide {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @OneToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "project_id", unique = true)
    private BrandProject project;

    private String title;

    @Column(name = "content_markdown", columnDefinition = "TEXT")
    private String contentMarkdown;

    @Column(name = "primary_hex")
    private String primaryHex;

    @Column(name = "secondary_hex")
    private String secondaryHex;

    @Column(name = "last_updated")
    private LocalDateTime lastUpdated;

    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }

    public BrandProject getProject() { return project; }
    public void setProject(BrandProject project) { this.project = project; }

    public String getTitle() { return title; }
    public void setTitle(String title) { this.title = title; }

    public String getContentMarkdown() { return contentMarkdown; }
    public void setContentMarkdown(String v) { this.contentMarkdown = v; }

    public String getPrimaryHex() { return primaryHex; }
    public void setPrimaryHex(String v) { this.primaryHex = v; }

    public String getSecondaryHex() { return secondaryHex; }
    public void setSecondaryHex(String v) { this.secondaryHex = v; }

    public LocalDateTime getLastUpdated() { return lastUpdated; }
    public void setLastUpdated(LocalDateTime v) { this.lastUpdated = v; }

}
