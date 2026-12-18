package com.example.proxibanque.entity;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import jakarta.persistence.FetchType;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.Table;
import lombok.Getter;
import lombok.Setter;
import org.hibernate.annotations.OnDelete;
import org.hibernate.annotations.OnDeleteAction;

import java.math.BigDecimal;
import java.time.LocalDateTime;

/**
 * Trace d'un mouvement. Une seule entite couvre les trois cas :
 * CREDIT (destination seule), DEBIT (source seule), VIREMENT (les deux).
 */
@Entity
@Getter
@Setter
@Table(name = "operations")
public class Operation {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Enumerated(EnumType.STRING)
    @Column(nullable = false, updatable = false)
    private TypeOperation type;

    @Column(nullable = false, precision = 19, scale = 2, updatable = false)
    private BigDecimal montant;

    @Column(name = "date_operation", nullable = false, updatable = false)
    private LocalDateTime dateOperation = LocalDateTime.now();

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "compte_source_id")
    @OnDelete(action = OnDeleteAction.CASCADE)
    private Compte compteSource;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "compte_destination_id")
    @OnDelete(action = OnDeleteAction.CASCADE)
    private Compte compteDestination;

    public static Operation credit(Compte compte, BigDecimal montant) {
        Operation operation = new Operation();
        operation.type = TypeOperation.CREDIT;
        operation.montant = montant;
        operation.compteDestination = compte;
        return operation;
    }

    public static Operation debit(Compte compte, BigDecimal montant) {
        Operation operation = new Operation();
        operation.type = TypeOperation.DEBIT;
        operation.montant = montant;
        operation.compteSource = compte;
        return operation;
    }

    public static Operation virement(Compte source, Compte destination, BigDecimal montant) {
        Operation operation = new Operation();
        operation.type = TypeOperation.VIREMENT;
        operation.montant = montant;
        operation.compteSource = source;
        operation.compteDestination = destination;
        return operation;
    }
}
