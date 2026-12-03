package com.example.ecommerce.controller;

import com.example.ecommerce.dto.RecommendationDto;
import com.example.ecommerce.service.RecommendationService;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequestMapping("/api/recommendations")
public class RecommendationController {
    private final RecommendationService service;

    public RecommendationController(RecommendationService service) { this.service = service; }

    @GetMapping("/{userId}")
    public List<RecommendationDto> recommend(@PathVariable String userId) {
        return service.recommend(userId);
    }
}
