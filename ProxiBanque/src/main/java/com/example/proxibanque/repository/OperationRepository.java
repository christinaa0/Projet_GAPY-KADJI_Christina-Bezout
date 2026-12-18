package com.example.proxibanque.repository;

import com.example.proxibanque.entity.Operation;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import java.util.List;

public interface OperationRepository extends JpaRepository<Operation, Long> {

    @Query("""
        select o from Operation o
        where o.compteSource.id = :compteId or o.compteDestination.id = :compteId
        order by o.dateOperation desc
        """)
    List<Operation> findByCompteId(@Param("compteId") Long compteId);
}
