package com.example.proxibanque.dto;

import com.example.proxibanque.entity.TypeCompte;

import java.math.BigDecimal;
import java.time.LocalDate;

public record CompteResponseDto(
    Long id,
    String numeroCompte,
    TypeCompte typeCompte,
    BigDecimal solde,
    LocalDate dateOuverture,
    BigDecimal decouvert,
    BigDecimal taux
) {
}
