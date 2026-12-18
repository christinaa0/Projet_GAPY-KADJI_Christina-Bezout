package com.example.proxibanque.entity;

import jakarta.persistence.Column;
import jakarta.persistence.DiscriminatorValue;
import jakarta.persistence.Entity;
import lombok.Getter;
import lombok.Setter;

import java.math.BigDecimal;

@Entity
@Getter
@Setter
@DiscriminatorValue("EPARGNE")
public class CompteEpargne extends Compte {
    public static final BigDecimal TAUX_PAR_DEFAUT = new BigDecimal("0.03");

    @Column(precision = 5, scale = 4)
    private BigDecimal taux = TAUX_PAR_DEFAUT;

    @Override
    public TypeCompte getTypeCompte() {
        return TypeCompte.EPARGNE;
    }

    @Override
    protected BigDecimal soldePlancher() {
        return BigDecimal.ZERO;
    }
}
