package com.example.proxibanque.dto;

import jakarta.validation.constraints.NotBlank;

public record ClientUpdateDto(
    @NotBlank(message = "le nom est obligatoire")
    String nom,

    @NotBlank(message = "le prenom est obligatoire")
    String prenom
) {
}
