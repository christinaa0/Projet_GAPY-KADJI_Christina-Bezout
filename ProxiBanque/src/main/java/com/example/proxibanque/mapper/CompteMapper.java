package com.example.proxibanque.mapper;

import com.example.proxibanque.dto.CompteCreateDto;
import com.example.proxibanque.dto.CompteResponseDto;
import com.example.proxibanque.entity.Compte;
import com.example.proxibanque.entity.CompteCourant;
import com.example.proxibanque.entity.CompteEpargne;
import org.springframework.stereotype.Component;

import java.math.BigDecimal;
import java.util.UUID;

/**
 * Ecrit a la main : Compte est abstraite, MapStruct ne sait pas choisir
 * la sous-classe a instancier ni lire les champs qui lui sont propres.
 */
@Component
public class CompteMapper {

    public Compte toEntity(CompteCreateDto dto) {
        Compte compte = switch (dto.typeCompte()) {
            case COURANT -> new CompteCourant();
            case EPARGNE -> new CompteEpargne();
        };
        compte.setNumeroCompte(genererNumeroCompte());
        compte.setSolde(dto.soldeInitial() == null ? BigDecimal.ZERO : dto.soldeInitial());
        return compte;
    }

    public CompteResponseDto toResponseDto(Compte compte) {
        return new CompteResponseDto(
            compte.getId(),
            compte.getNumeroCompte(),
            compte.getTypeCompte(),
            compte.getSolde(),
            compte.getDateOuverture(),
            compte instanceof CompteCourant courant ? courant.getDecouvert() : null,
            compte instanceof CompteEpargne epargne ? epargne.getTaux() : null
        );
    }

    private String genererNumeroCompte() {
        return "PB" + UUID.randomUUID().toString().replace("-", "").substring(0, 14).toUpperCase();
    }
}
