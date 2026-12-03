package com.example.ecommerce.controller;

import com.example.ecommerce.dto.InteractionRequest;
import com.example.ecommerce.service.InteractionService;
import jakarta.validation.Valid;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/interactions")
public class InteractionController {
    private final InteractionService service;

    public InteractionController(InteractionService service) { this.service = service; }

    @PostMapping
    public ResponseEntity<Void> record(@Valid @RequestBody InteractionRequest request) {
        service.record(request);
        return ResponseEntity.noContent().build();
    }
}
