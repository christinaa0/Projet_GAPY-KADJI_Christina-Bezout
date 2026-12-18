package com.example.proxibanque.repository;

import com.example.proxibanque.entity.Compte;
import org.springframework.data.jpa.repository.JpaRepository;

public interface CompteRepository extends JpaRepository<Compte, Long> {
    boolean existsByNumeroCompte(String numeroCompte);
}
