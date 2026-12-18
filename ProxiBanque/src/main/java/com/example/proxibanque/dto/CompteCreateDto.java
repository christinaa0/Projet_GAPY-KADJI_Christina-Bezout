package com.example.proxibanque.dto;

import com.example.proxibanque.entity.TypeCompte;

import java.math.BigDecimal;

public record CompteCreateDto(
    TypeCompte typeCompte,
    BigDecimal soldeInitial
) {
}
