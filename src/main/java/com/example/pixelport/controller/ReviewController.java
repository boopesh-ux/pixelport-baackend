package com.example.pixelport.controller;

import com.example.pixelport.dto.ReviewDto;
import com.example.pixelport.services.ReviewService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/reviews")
@CrossOrigin(origins = "*")
public class ReviewController {

    @Autowired
    private ReviewService reviewService;

    @PostMapping("/process")
    public String processReview(@RequestBody ReviewDto dto) {
        reviewService.processReview(dto);
        return "Review processed successfully";
    }

}
