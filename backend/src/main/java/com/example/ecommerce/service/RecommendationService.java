package com.example.ecommerce.service;

import com.example.ecommerce.dto.RecommendationDto;
import com.example.ecommerce.model.Interaction;
import com.example.ecommerce.model.Product;
import com.example.ecommerce.repository.InteractionRepository;
import com.example.ecommerce.repository.ProductRepository;
import org.springframework.stereotype.Service;

import java.util.*;
import java.util.stream.Collectors;

@Service
public class RecommendationService {
    private final ProductRepository products;
    private final InteractionRepository interactions;

    public RecommendationService(ProductRepository products, InteractionRepository interactions) {
        this.products = products;
        this.interactions = interactions;
    }

    public List<RecommendationDto> recommend(String userId) {
        List<Interaction> history = interactions.findByUserId(userId);
        Set<Long> seen = history.stream()
                .map(i -> i.getProduct().getId()).collect(Collectors.toSet());

        Map<String, Double> categoryAffinity = new HashMap<>();
        Map<String, Double> tagAffinity = new HashMap<>();

        for (Interaction interaction : history) {
            Product p = interaction.getProduct();
            double weight = switch (interaction.getType()) {
                case VIEW -> 1.0;
                case CLICK -> 2.0;
                case PURCHASE -> 4.0;
            };
            categoryAffinity.merge(p.getCategory().toLowerCase(), weight, Double::sum);
            for (String tag : p.tagList()) tagAffinity.merge(tag, weight, Double::sum);
        }

        double maxAffinity = Math.max(1.0,
                Math.max(categoryAffinity.values().stream().mapToDouble(Double::doubleValue).max().orElse(1),
                         tagAffinity.values().stream().mapToDouble(Double::doubleValue).max().orElse(1)));

        return products.findAll().stream()
                .filter(p -> !seen.contains(p.getId()))
                .map(p -> {
                    double categoryScore = categoryAffinity.getOrDefault(p.getCategory().toLowerCase(), 0.0) / maxAffinity;
                    double tagScore = p.tagList().stream()
                            .mapToDouble(t -> tagAffinity.getOrDefault(t, 0.0)).sum();
                    tagScore = Math.min(1.0, tagScore / (maxAffinity * 2.0));
                    double popularityScore = Math.min(1.0, Math.max(0, p.getPopularity()) / 100.0);
                    double score = categoryScore * 0.50 + tagScore * 0.35 + popularityScore * 0.15;
                    String reason = categoryScore > 0
                            ? "Matches a category you interacted with"
                            : tagScore > 0 ? "Matches your product interests" : "Popular with shoppers";
                    return RecommendationDto.from(p, score, reason);
                })
                .sorted(Comparator.comparingDouble(RecommendationDto::score).reversed())
                .limit(8)
                .toList();
    }
}
