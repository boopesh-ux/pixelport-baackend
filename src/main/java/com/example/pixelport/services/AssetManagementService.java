package com.example.pixelport.services;

import com.example.pixelport.dto.AssetUploadDto;
import com.example.pixelport.entity.*;
import com.example.pixelport.exception.ResourceNotFoundException;
import com.example.pixelport.repository.*;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class AssetManagementService {

    @Autowired private BrandAssetRepository assetRepository;
    @Autowired private BrandProjectRepository projectRepository;
    @Autowired private SystemUserRepository userRepository;

    public BrandAsset uploadAsset(AssetUploadDto dto) {
        BrandProject project = projectRepository.findById(dto.getProjectId())
            .orElseThrow(() -> new ResourceNotFoundException(
                "Project not found with id: " + dto.getProjectId()));

        long available = project.getStorageLimit() - project.getCurrentUsage();
        if (dto.getFileSize() > available) {
            throw new RuntimeException("Storage limit exceeded. Available: "
                + available + " bytes, requested: " + dto.getFileSize() + " bytes.");
        }

        BrandAsset asset = new BrandAsset();
        asset.setTitle(dto.getTitle());
        asset.setFileUrl(dto.getFileUrl());
        asset.setFileType(dto.getFileType());
        asset.setFileSize(dto.getFileSize());
        asset.setStatus("PENDING");
        asset.setProject(project);

        if (dto.getUploaderId() != null) {
            userRepository.findById(dto.getUploaderId())
                .ifPresent(asset::setUploader);
        }

        project.setCurrentUsage(project.getCurrentUsage() + dto.getFileSize());
        projectRepository.save(project);
        return assetRepository.save(asset);
    }

    public void deleteAsset(Long assetId) {
        BrandAsset asset = assetRepository.findById(assetId)
            .orElseThrow(() -> new ResourceNotFoundException(
                "Asset not found with id: " + assetId));
        BrandProject project = asset.getProject();
        if (project != null) {
            project.setCurrentUsage(project.getCurrentUsage() - asset.getFileSize());
            projectRepository.save(project);
        }
        assetRepository.delete(asset);
    }

    public List<BrandAsset> getAllAssets() {
        return assetRepository.findAll();
    }

    public BrandAsset updateAsset(Long id, AssetUploadDto dto) {
        BrandAsset asset = assetRepository.findById(id)
            .orElseThrow(() -> new ResourceNotFoundException(
                "Asset not found with id: " + id));
        asset.setTitle(dto.getTitle());
        return assetRepository.save(asset);
    }

}
