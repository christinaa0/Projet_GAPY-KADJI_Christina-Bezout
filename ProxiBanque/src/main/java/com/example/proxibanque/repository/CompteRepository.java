package com.example.proxibanque.repository;

import com.example.proxibanque.entity.Compte;
import jakarta.persistence.LockModeType;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Lock;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import java.util.List;
import java.util.Optional;

public interface CompteRepository extends JpaRepository<Compte, Long> {
    List<Compte> findByClientId(Long clientId);

    /** Verrouille la ligne jusqu'a la fin de la transaction : deux operations
     *  simultanees sur le meme compte ne peuvent pas s'ecraser l'une l'autre. */
    @Lock(LockModeType.PESSIMISTIC_WRITE)
    @Query("select c from Compte c where c.id = :id")
    Optional<Compte> findByIdPourMiseAJour(@Param("id") Long id);
}
