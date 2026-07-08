package com.example.pixelport.controller;

import com.example.pixelport.dto.ProjectCreationDto;
import com.example.pixelport.entity.BrandProject;
import com.example.pixelport.services.ProjectService;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.*;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/projects")
@CrossOrigin(origins = "*")
public class ProjectController {

    @Autowired
    private ProjectService projectService;

    @GetMapping
    public List<BrandProject> getAll() {
        return projectService.getAllProjects();
    }

    @GetMapping("/{id}")
    public BrandProject getById(@PathVariable Long id) {
        return projectService.getProjectById(id);
    }

    @PostMapping
    public ResponseEntity<BrandProject> create(@Valid @RequestBody
ProjectCreationDto dto) {
        BrandProject project = projectService.createProject(dto);
        return ResponseEntity.status(HttpStatus.CREATED).body(project);
    }

    @PutMapping("/{id}")
    public BrandProject update(@PathVariable Long id,
                               @Valid @RequestBody ProjectCreationDto
dto) {
        return projectService.updateProject(id, dto);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> delete(@PathVariable Long id) {
        projectService.deleteProject(id);
        return ResponseEntity.noContent().build();
    }

}
