package com.example.ecommerce.dto;

import com.example.ecommerce.model.Interaction;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;

public record InteractionRequest(
        @NotBlank String userId,
        @NotNull Long productId,
        @NotNull Interaction.Type type
) {}
