package com.example.pixelport.services;

import com.example.pixelport.dto.GuideUpdateDto;
import com.example.pixelport.entity.BrandGuide;
import com.example.pixelport.entity.BrandProject;
import com.example.pixelport.exception.ResourceNotFoundException;
import com.example.pixelport.repository.BrandGuideRepository;
import com.example.pixelport.repository.BrandProjectRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;

@Service
public class GuideService {

    @Autowired
    private BrandGuideRepository guideRepository;

    @Autowired
    private BrandProjectRepository projectRepository;

    public BrandGuide updateGuide(Long projectId, GuideUpdateDto dto) {
        BrandProject project = projectRepository.findById(projectId)
                .orElseThrow(() ->
                        new ResourceNotFoundException(
                                "Project not found with id: " + projectId));

        BrandGuide guide = guideRepository.findByProjectId(projectId)
                .orElse(new BrandGuide());

        guide.setProject(project);
        guide.setTitle(dto.getTitle());
        guide.setContentMarkdown(dto.getContentMarkdown());
        guide.setPrimaryHex(dto.getPrimaryHex());
        guide.setSecondaryHex(dto.getSecondaryHex());
        guide.setLastUpdated(LocalDateTime.now());
        return guideRepository.save(guide);
    }

    public BrandGuide getGuideByProject(Long projectId) {
        return guideRepository.findByProjectId(projectId)
                .orElseThrow(() ->
                        new ResourceNotFoundException(
                                "Brand Guide not found for Project ID: " + projectId));
    }

}
