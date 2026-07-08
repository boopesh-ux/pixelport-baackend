package com.example.pixelport.repository;

import com.example.pixelport.entity.BrandProject;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

import java.util.List;

public interface BrandProjectRepository extends JpaRepository<BrandProject, Long> {

    @Query("SELECT p FROM BrandProject p WHERE p.currentUsage > p.storageLimit * 0.9")
    List<BrandProject> findProjectsNearCapacity();

}
