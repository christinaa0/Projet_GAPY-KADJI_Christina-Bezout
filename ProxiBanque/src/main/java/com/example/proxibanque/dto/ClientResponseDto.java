package com.example.proxibanque.dto;

import java.util.List;

public record ClientResponseDto(
    Long id,
    String nom,
    String prenom,
    List<CompteResponseDto> comptes
) {
}
