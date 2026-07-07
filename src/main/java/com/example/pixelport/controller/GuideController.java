package com.example.pixelport.controller;

import com.example.pixelport.dto.GuideUpdateDto;
import com.example.pixelport.entity.BrandGuide;
import com.example.pixelport.services.GuideService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/guides")
@CrossOrigin(origins = "*")
public class GuideController {

    @Autowired
    private GuideService guideService;

    @PostMapping("/project/{projectId}")
    public BrandGuide createGuide(
            @PathVariable Long projectId,
            @RequestBody GuideUpdateDto dto) {
        return guideService.updateGuide(projectId, dto);
    }

    @PutMapping("/project/{projectId}")
    public BrandGuide updateGuide(
            @PathVariable Long projectId,
            @RequestBody GuideUpdateDto dto) {
        return guideService.updateGuide(projectId, dto);
    }

    @GetMapping("/project/{projectId}")
    public BrandGuide getGuideByProject(
            @PathVariable Long projectId) {
        return guideService.getGuideByProject(projectId);
    }

}
