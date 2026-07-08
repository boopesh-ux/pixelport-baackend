package com.example.pixelport.controller;

import com.example.pixelport.dto.AssetUploadDto;
import com.example.pixelport.entity.BrandAsset;
import com.example.pixelport.services.AssetManagementService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/assets")
@CrossOrigin(origins = "*")
public class AssetController {

    @Autowired
    private AssetManagementService assetService;

    @PostMapping("/upload")
    public BrandAsset uploadAsset(@RequestBody AssetUploadDto dto) {
        return assetService.uploadAsset(dto);
    }

    @GetMapping
    public List<BrandAsset> getAllAssets() {
        return assetService.getAllAssets();
    }

    @PutMapping("/{id}")
    public BrandAsset updateAsset(@PathVariable Long id,
                                  @RequestBody AssetUploadDto dto) {
        return assetService.updateAsset(id, dto);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteAsset(@PathVariable Long id) {
        assetService.deleteAsset(id);
        return ResponseEntity.noContent().build();
    }

}
