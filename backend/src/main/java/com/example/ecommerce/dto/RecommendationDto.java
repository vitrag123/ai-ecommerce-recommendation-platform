package com.example.ecommerce.dto;

import com.example.ecommerce.model.Product;
import java.math.BigDecimal;

public record RecommendationDto(
        Long productId,
        String name,
        String description,
        String category,
        BigDecimal price,
        String imageUrl,
        double score,
        String reason
) {
    public static RecommendationDto from(Product p, double score, String reason) {
        return new RecommendationDto(p.getId(), p.getName(), p.getDescription(),
                p.getCategory(), p.getPrice(), p.getImageUrl(),
                Math.round(score * 100.0) / 100.0, reason);
    }
}
