package com.example.proxibanque.dto;

import jakarta.validation.Valid;
import jakarta.validation.constraints.NotBlank;

import java.util.List;

public record ClientCreateDto(
    @NotBlank(message = "le nom est obligatoire")
    String nom,

    @NotBlank(message = "le prenom est obligatoire")
    String prenom,

    List<@Valid CompteCreateDto> comptes
) {
}
