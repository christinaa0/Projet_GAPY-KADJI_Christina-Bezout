package com.example.proxibanque.dto;

import com.example.proxibanque.entity.TypeCompte;

import java.math.BigDecimal;

public record CompteResponseDto(
    Long id,
    String numeroCompte,
    BigDecimal solde,
    TypeCompte typeCompte
) {
}
