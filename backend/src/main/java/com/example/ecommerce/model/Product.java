package com.example.ecommerce.model;

import jakarta.persistence.*;
import java.math.BigDecimal;
import java.util.Arrays;
import java.util.List;

@Entity
@Table(name = "products")
public class Product {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false)
    private String name;

    @Column(nullable = false, length = 1200)
    private String description;

    @Column(nullable = false)
    private String category;

    @Column(nullable = false)
    private BigDecimal price;

    private String tags;
    private int popularity;
    private String imageUrl;

    protected Product() {}

    public Product(String name, String description, String category, BigDecimal price,
                   String tags, int popularity, String imageUrl) {
        this.name = name;
        this.description = description;
        this.category = category;
        this.price = price;
        this.tags = tags;
        this.popularity = popularity;
        this.imageUrl = imageUrl;
    }

    public List<String> tagList() {
        if (tags == null || tags.isBlank()) return List.of();
        return Arrays.stream(tags.split(","))
                .map(String::trim).map(String::toLowerCase).filter(s -> !s.isBlank()).toList();
    }

    public Long getId() { return id; }
    public String getName() { return name; }
    public String getDescription() { return description; }
    public String getCategory() { return category; }
    public BigDecimal getPrice() { return price; }
    public String getTags() { return tags; }
    public int getPopularity() { return popularity; }
    public String getImageUrl() { return imageUrl; }
}
