package com.example.proxibanque.dto;

import com.example.proxibanque.entity.TypeOperation;

import java.math.BigDecimal;
import java.time.LocalDateTime;

public record OperationResponseDto(
    Long id,
    TypeOperation type,
    BigDecimal montant,
    LocalDateTime dateOperation,
    Long compteSourceId,
    Long compteDestinationId
) {
}
