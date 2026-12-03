package com.example.ecommerce.service;

import com.example.ecommerce.dto.InteractionRequest;
import com.example.ecommerce.model.Interaction;
import com.example.ecommerce.model.Product;
import com.example.ecommerce.repository.InteractionRepository;
import com.example.ecommerce.repository.ProductRepository;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;

@Service
public class InteractionService {
    private final InteractionRepository interactions;
    private final ProductRepository products;

    public InteractionService(InteractionRepository interactions, ProductRepository products) {
        this.interactions = interactions;
        this.products = products;
    }

    public void record(InteractionRequest request) {
        Product product = products.findById(request.productId())
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "Product not found"));
        interactions.save(new Interaction(request.userId(), product, request.type()));
    }
}
