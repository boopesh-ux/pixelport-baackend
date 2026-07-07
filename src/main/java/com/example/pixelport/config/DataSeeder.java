package com.example.pixelport.config;

import com.example.pixelport.entity.*;
import com.example.pixelport.repository.*;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.CommandLineRunner;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.stereotype.Component;

import java.time.LocalDateTime;
import java.util.Arrays;

@Component
public class DataSeeder implements CommandLineRunner {

    @Autowired
    private SystemUserRepository userRepository;

    @Autowired
    private BrandProjectRepository projectRepository;

    @Autowired
    private BrandAssetRepository assetRepository;

    @Autowired
    private BrandGuideRepository guideRepository;

    private final BCryptPasswordEncoder passwordEncoder = new BCryptPasswordEncoder();

    @Override
    public void run(String... args) throws Exception {
        if (userRepository.count() > 0) {
            System.out.println("Database already seeded. Skipping seeding.");
            return;
        }

        System.out.println("Starting database seeding for PixelPort...");

        // 1. Seed Users (passwords hashed using BCrypt)
        SystemUser admin = SystemUser.builder()
                .username("admin")
                .passwordHash(passwordEncoder.encode("admin123"))
                .email("admin@pixelport.com")
                .role("SYSTEM_ADMIN")
                .isActive(true)
                .build();

        SystemUser manager = SystemUser.builder()
                .username("manager")
                .passwordHash(passwordEncoder.encode("manager123"))
                .email("manager@pixelport.com")
                .role("BRAND_MANAGER")
                .isActive(true)
                .build();

        SystemUser creative = SystemUser.builder()
                .username("creative")
                .passwordHash(passwordEncoder.encode("creative123"))
                .email("creative@pixelport.com")
                .role("CREATIVE_CONTRIBUTOR")
                .isActive(true)
                .build();

        SystemUser stakeholder = SystemUser.builder()
                .username("stakeholder")
                .passwordHash(passwordEncoder.encode("stakeholder123"))
                .email("stakeholder@pixelport.com")
                .role("STAKEHOLDER")
                .isActive(true)
                .build();

        userRepository.saveAll(Arrays.asList(admin, manager, creative, stakeholder));

        // 2. Seed Projects with pre-calculated usage to avoid orphanRemoval re-save issues
        // Project 1: Netflix Redesign 2026 (10 GB)
        BrandProject p1 = new BrandProject();
        p1.setName("Netflix Redesign 2026");
        p1.setClientName("Netflix Global");
        p1.setStorageLimit(10737418240L); // 10 GB
        p1.setCurrentUsage(1115000000L); // ~1.115 GB (a1 + a2 + a3)
        p1.setCreatedAt(LocalDateTime.now().minusDays(10));
        p1 = projectRepository.save(p1);

        // Project 2: Stranger Things Promo (5 GB)
        BrandProject p2 = new BrandProject();
        p2.setName("Stranger Things Promo");
        p2.setClientName("Netflix Originals");
        p2.setStorageLimit(5368709120L); // 5 GB
        p2.setCurrentUsage(3700000000L); // ~3.7 GB (a4 + a5)
        p2.setCreatedAt(LocalDateTime.now().minusDays(5));
        p2 = projectRepository.save(p2);

        // Project 3: Squid Game Launch S2 (2 GB)
        BrandProject p3 = new BrandProject();
        p3.setName("Squid Game Launch S2");
        p3.setClientName("Netflix APAC");
        p3.setStorageLimit(2147483648L); // 2 GB
        p3.setCurrentUsage(970000000L); // ~970 MB (a6 + a7)
        p3.setCreatedAt(LocalDateTime.now().minusDays(2));
        p3 = projectRepository.save(p3);

        // 3. Seed Brand Guides
        BrandGuide g1 = new BrandGuide();
        g1.setProject(p1);
        g1.setTitle("Netflix Core Branding Guidelines");
        g1.setPrimaryHex("#E50914");
        g1.setSecondaryHex("#221F1F");
        g1.setLastUpdated(LocalDateTime.now());
        g1.setContentMarkdown("# Netflix Redesign 2026 Core Brand Style Guide\n\n" +
                "## Typography\n" +
                "- Main Font: **Netflix Sans** (or Inter for Web fallbacks)\n\n" +
                "## Colors\n" +
                "- Netflix Red: `#E50914` (Primary brand accent)\n" +
                "- Charcoal Black: `#141414` (Primary background layout)\n" +
                "- Pure White: `#FFFFFF` (Heading fonts)\n\n" +
                "## Imagery Rules\n" +
                "- Always use high contrast cinematic thumbnails.\n" +
                "- Gradient overlay shadows are required at the bottom of poster cards.");
        guideRepository.save(g1);

        BrandGuide g2 = new BrandGuide();
        g2.setProject(p2);
        g2.setTitle("Stranger Things Brand Guide");
        g2.setPrimaryHex("#FF0000");
        g2.setSecondaryHex("#000000");
        g2.setLastUpdated(LocalDateTime.now().minusDays(3));
        g2.setContentMarkdown("# Stranger Things Season 5 Promotional Identity\n\n" +
                "## Aesthetics\n" +
                "- Font: **ITC Benguiat** (with glowing red outline)\n" +
                "- Mood: 1980s retro sci-fi mystery\n\n" +
                "## Creative Constraints\n" +
                "- Visual assets must utilize high saturation reds, dark navy blues, and shadows.\n" +
                "- Include the glowing retro text treatment on all poster graphics.");
        guideRepository.save(g2);

        // 4. Seed Brand Assets
        // Assets for Netflix Redesign
        BrandAsset a1 = new BrandAsset();
        a1.setTitle("Netflix Primary Red Logo");
        a1.setFileUrl("https://upload.wikimedia.org/wikipedia/commons/0/08/Netflix_2015_logo.svg");
        a1.setFileType("image/svg+xml");
        a1.setFileSize(250000000L); // 250MB
        a1.setStatus("APPROVED");
        a1.setUploader(manager);
        a1.setProject(p1);
        assetRepository.save(a1);

        BrandAsset a2 = new BrandAsset();
        a2.setTitle("Web Redesign Dashboard Concept");
        a2.setFileUrl("https://images.unsplash.com/photo-1522071820081-009f0129c71c?w=800");
        a2.setFileType("image/jpeg");
        a2.setFileSize(850000000L); // 850MB
        a2.setStatus("APPROVED");
        a2.setUploader(admin);
        a2.setProject(p1);
        assetRepository.save(a2);

        BrandAsset a3 = new BrandAsset();
        a3.setTitle("Marketing Copy Deck Draft");
        a3.setFileUrl("https://example.com/netflix-q3-copy.pdf");
        a3.setFileType("application/pdf");
        a3.setFileSize(15000000L); // 15MB
        a3.setStatus("PENDING");
        a3.setUploader(creative);
        a3.setProject(p1);
        assetRepository.save(a3);

        // Assets for Stranger Things Promo
        BrandAsset a4 = new BrandAsset();
        a4.setTitle("Stranger Things S5 Official Poster");
        a4.setFileUrl("https://images.unsplash.com/photo-1626814026160-2237a95fc5a0?w=800");
        a4.setFileType("image/jpeg");
        a4.setFileSize(2500000000L); // 2.5GB
        a4.setStatus("APPROVED");
        a4.setUploader(admin);
        a4.setProject(p2);
        assetRepository.save(a4);

        BrandAsset a5 = new BrandAsset();
        a5.setTitle("Retro Sound FX Toolkit (FLAC)");
        a5.setFileUrl("https://example.com/synth-retro-fx.zip");
        a5.setFileType("application/zip");
        a5.setFileSize(1200000000L); // 1.2GB
        a5.setStatus("PENDING");
        a5.setUploader(creative);
        a5.setProject(p2);
        assetRepository.save(a5);

        // Assets for Squid Game S2
        BrandAsset a6 = new BrandAsset();
        a6.setTitle("Green Tracksuit Icon Vector");
        a6.setFileUrl("https://images.unsplash.com/photo-1542751371-adc38448a05e?w=800");
        a6.setFileType("image/png");
        a6.setFileSize(120000000L); // 120MB
        a6.setStatus("APPROVED");
        a6.setUploader(manager);
        a6.setProject(p3);
        assetRepository.save(a6);

        BrandAsset a7 = new BrandAsset();
        a7.setTitle("Squid Game Trailer Promo H264");
        a7.setFileUrl("https://example.com/squid-game-teaser.mp4");
        a7.setFileType("video/mp4");
        a7.setFileSize(850000000L); // 850MB
        a7.setStatus("REJECTED");
        a7.setUploader(creative);
        a7.setProject(p3);
        assetRepository.save(a7);

        System.out.println("PixelPort database seeding complete!");
    }
}