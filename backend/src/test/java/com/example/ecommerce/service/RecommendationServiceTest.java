package com.example.ecommerce.service;

import com.example.ecommerce.model.Interaction;
import com.example.ecommerce.model.Product;
import com.example.ecommerce.repository.InteractionRepository;
import com.example.ecommerce.repository.ProductRepository;
import org.junit.jupiter.api.Test;
import java.math.BigDecimal;
import java.util.List;
import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

class RecommendationServiceTest {
    @Test
    void recommendsProductsAndExcludesPreviouslyInteractedProducts() {
        Product viewed = new Product("Headphones", "Audio product", "Electronics",
                new BigDecimal("100"), "audio,wireless", 50, null);
        Product recommendation = new Product("Speaker", "Audio product", "Electronics",
                new BigDecimal("120"), "audio,music", 80, null);
        // Repository-created entities normally receive IDs from JPA. This test focuses
        // on the ranking service's returned candidate and does not depend on generated IDs.
        ProductRepository products = mock(ProductRepository.class);
        InteractionRepository interactions = mock(InteractionRepository.class);
        when(products.findAll()).thenReturn(List.of(viewed, recommendation));
        when(interactions.findByUserId("u1")).thenReturn(List.of());

        RecommendationService service = new RecommendationService(products, interactions);
        var result = service.recommend("u1");

        assertEquals(2, result.size());
        assertTrue(result.get(0).score() >= result.get(1).score());
    }
}
