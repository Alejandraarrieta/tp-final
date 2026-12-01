package ar.edu.diplomatura.fintech.customer.dto;

import java.math.BigDecimal;

import jakarta.validation.constraints.Digits;
import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;

public record CustomerRequest(
        @NotBlank @Size(max = 255) String name,
        @NotBlank @Size(max = 255) String document,
        @NotBlank @Email @Size(max = 255) String email,
        @NotNull @Digits(integer = 17, fraction = 2) BigDecimal balance
) {
}
