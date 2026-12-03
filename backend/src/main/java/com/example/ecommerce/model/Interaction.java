package com.example.ecommerce.model;

import jakarta.persistence.*;
import java.time.Instant;

@Entity
@Table(name = "interactions")
public class Interaction {
    public enum Type { VIEW, CLICK, PURCHASE }

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false)
    private String userId;

    @ManyToOne(optional = false)
    private Product product;

    @Enumerated(EnumType.STRING)
    @Column(nullable = false)
    private Type type;

    @Column(nullable = false)
    private Instant createdAt;

    protected Interaction() {}

    public Interaction(String userId, Product product, Type type) {
        this.userId = userId;
        this.product = product;
        this.type = type;
        this.createdAt = Instant.now();
    }

    public String getUserId() { return userId; }
    public Product getProduct() { return product; }
    public Type getType() { return type; }
}
