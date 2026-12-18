package com.example.proxibanque.entity;

import com.example.proxibanque.exception.SoldeInsuffisantException;
import jakarta.persistence.Column;
import jakarta.persistence.DiscriminatorColumn;
import jakarta.persistence.DiscriminatorType;
import jakarta.persistence.Entity;
import jakarta.persistence.FetchType;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Inheritance;
import jakarta.persistence.InheritanceType;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.Table;
import jakarta.persistence.Transient;
import jakarta.persistence.UniqueConstraint;
import lombok.Getter;
import lombok.Setter;

import java.math.BigDecimal;
import java.time.LocalDate;

@Entity
@Getter
@Setter
@Table(
    name = "comptes",
    uniqueConstraints = @UniqueConstraint(columnNames = "numero_compte")
)
@Inheritance(strategy = InheritanceType.SINGLE_TABLE)
@DiscriminatorColumn(name = "type_compte", discriminatorType = DiscriminatorType.STRING)
public abstract class Compte {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(name = "numero_compte", nullable = false, updatable = false)
    private String numeroCompte;

    @Column(nullable = false, precision = 19, scale = 2)
    private BigDecimal solde = BigDecimal.ZERO;

    @Column(name = "date_ouverture", nullable = false, updatable = false)
    private LocalDate dateOuverture = LocalDate.now();

    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumn(name = "client_id", nullable = false)
    private Client client;

    @Transient
    public abstract TypeCompte getTypeCompte();

    /** Solde en dessous duquel un debit est refuse. */
    protected abstract BigDecimal soldePlancher();

    public void crediter(BigDecimal montant) {
        solde = solde.add(montant);
    }

    public void debiter(BigDecimal montant) {
        BigDecimal nouveauSolde = solde.subtract(montant);
        if (nouveauSolde.compareTo(soldePlancher()) < 0) {
            throw new SoldeInsuffisantException(
                "Solde insuffisant sur le compte " + numeroCompte
            );
        }
        solde = nouveauSolde;
    }
}
