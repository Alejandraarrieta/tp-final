package ar.edu.diplomatura.fintech.customer.dto;

import java.math.BigDecimal;

public record CustomerResponse(Long id, String name, String document, String email, BigDecimal balance) {
}
