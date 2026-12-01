package ar.edu.diplomatura.fintech.product.dto;

import ar.edu.diplomatura.fintech.product.entity.ProductType;

public record ProductResponse(Long id, Long customerId, String name, ProductType type) {
}
