package com.example.ecommerce.config;

import com.example.ecommerce.model.Product;
import com.example.ecommerce.repository.ProductRepository;
import org.springframework.boot.CommandLineRunner;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import java.math.BigDecimal;
import java.util.List;

@Configuration
public class DataSeeder {
    @Bean
    CommandLineRunner seedProducts(ProductRepository repository) {
        return args -> {
            if (repository.count() > 0) return;
            repository.saveAll(List.of(
                new Product("Wireless Headphones", "Comfortable over-ear headphones with clear sound and long battery life.", "Electronics", new BigDecimal("2499.00"), "audio,wireless,music,headphones", 92, "https://images.unsplash.com/photo-1505740420928-5e560c06d30e?w=700"),
                new Product("Smart Watch", "Track daily activity, notifications, and workouts from your wrist.", "Electronics", new BigDecimal("3999.00"), "wearable,fitness,smart,watch", 86, "https://images.unsplash.com/photo-1523275335684-37898b6baf30?w=700"),
                new Product("Running Shoes", "Lightweight everyday running shoes with cushioned support.", "Fashion", new BigDecimal("2199.00"), "fitness,running,sports,shoes", 90, "https://images.unsplash.com/photo-1542291026-7eec264c27ff?w=700"),
                new Product("Travel Backpack", "Durable backpack with laptop storage and multiple compartments.", "Accessories", new BigDecimal("1599.00"), "travel,bags,laptop,outdoors", 73, "https://images.unsplash.com/photo-1553062407-98eeb64c6a62?w=700"),
                new Product("Bluetooth Speaker", "Portable speaker for music at home or outdoors.", "Electronics", new BigDecimal("1799.00"), "audio,wireless,music,speaker", 88, "https://images.unsplash.com/photo-1608043152269-423dbba4e7e1?w=700"),
                new Product("Yoga Mat", "Non-slip exercise mat for yoga, stretching, and home workouts.", "Fitness", new BigDecimal("799.00"), "fitness,yoga,exercise,wellness", 79, "https://images.unsplash.com/photo-1592432678016-e910b452f9a2?w=700"),
                new Product("Classic Sunglasses", "Lightweight sunglasses for everyday outdoor use.", "Fashion", new BigDecimal("999.00"), "fashion,summer,accessories,outdoors", 67, "https://images.unsplash.com/photo-1511499767150-a48a237f0083?w=700"),
                new Product("Mechanical Keyboard", "Tactile keyboard designed for productive desk setups.", "Electronics", new BigDecimal("3299.00"), "computer,keyboard,desk,technology", 81, "https://images.unsplash.com/photo-1587829741301-dc798b83add3?w=700")
            ));
        };
    }
}
