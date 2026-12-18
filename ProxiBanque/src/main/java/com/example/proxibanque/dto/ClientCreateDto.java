package com.example.proxibanque.dto;

import java.util.List;

public record ClientCreateDto(
    String nom,
    String prenom,
    List<CompteCreateDto> comptes
) {
}
