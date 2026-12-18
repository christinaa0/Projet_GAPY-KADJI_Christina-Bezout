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
@DiscriminatorValue("COURANT")
public class CompteCourant extends Compte {
    public static final BigDecimal DECOUVERT_PAR_DEFAUT = new BigDecimal("1000.00");

    @Column(precision = 19, scale = 2)
    private BigDecimal decouvert = DECOUVERT_PAR_DEFAUT;

    @Override
    public TypeCompte getTypeCompte() {
        return TypeCompte.COURANT;
    }

    @Override
    protected BigDecimal soldePlancher() {
        return decouvert.negate();
    }
}
