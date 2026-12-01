package ar.edu.diplomatura.fintech.product.dto;

import ar.edu.diplomatura.fintech.product.entity.ProductType;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;
import jakarta.validation.constraints.Size;

public record ProductRequest(
        @NotNull @Positive Long customerId,
        @NotBlank @Size(max = 255) String name,
        @NotNull ProductType type
) {
}
