package com.example.proxibanque.dto;

import jakarta.validation.constraints.DecimalMin;
import jakarta.validation.constraints.NotNull;

import java.math.BigDecimal;

public record MontantDto(
    @NotNull(message = "le montant est obligatoire")
    @DecimalMin(value = "0.01", message = "le montant doit etre strictement positif")
    BigDecimal montant
) {
}
