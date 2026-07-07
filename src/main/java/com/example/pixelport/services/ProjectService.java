package com.example.pixelport.services;

import com.example.pixelport.dto.ProjectCreationDto;
import com.example.pixelport.entity.BrandProject;
import com.example.pixelport.exception.ResourceNotFoundException;
import com.example.pixelport.repository.BrandProjectRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
public class ProjectService {

    @Autowired
    private BrandProjectRepository projectRepository;

    public BrandProject createProject(ProjectCreationDto dto) {
        BrandProject project = new BrandProject();
        project.setName(dto.getName());
        project.setClientName(dto.getClientName());
        project.setStorageLimit(dto.getStorageLimit());
        project.setCurrentUsage(0L);
        return projectRepository.save(project);
    }

    public List<BrandProject> getAllProjects() {
        return projectRepository.findAll();
    }

    public BrandProject getProjectById(Long id) {
        return projectRepository.findById(id)
            .orElseThrow(() -> new ResourceNotFoundException(
                "Project not found with id: " + id));
    }

    public BrandProject updateProject(Long id, ProjectCreationDto dto) {
        BrandProject project = getProjectById(id);
        project.setName(dto.getName());
        project.setClientName(dto.getClientName());
        project.setStorageLimit(dto.getStorageLimit());
        return projectRepository.save(project);
    }

    @Transactional
    public void deleteProject(Long id) {
        BrandProject project = getProjectById(id);
        projectRepository.delete(project);
    }

}
