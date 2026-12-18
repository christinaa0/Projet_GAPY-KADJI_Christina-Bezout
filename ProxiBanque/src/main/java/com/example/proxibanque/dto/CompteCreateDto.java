package com.example.proxibanque.dto;

import com.example.proxibanque.entity.TypeCompte;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.PositiveOrZero;

import java.math.BigDecimal;

public record CompteCreateDto(
    @NotNull(message = "le type de compte est obligatoire (COURANT ou EPARGNE)")
    TypeCompte typeCompte,

    @PositiveOrZero(message = "le solde initial ne peut pas etre negatif")
    BigDecimal soldeInitial
) {
}
