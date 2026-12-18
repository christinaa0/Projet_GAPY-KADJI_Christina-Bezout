package com.example.proxibanque.service;

import com.example.proxibanque.dto.MontantDto;
import com.example.proxibanque.dto.OperationResponseDto;
import com.example.proxibanque.dto.VirementDto;

import java.util.List;

public interface OperationService {
    OperationResponseDto crediter(Long compteId, MontantDto dto);
    OperationResponseDto debiter(Long compteId, MontantDto dto);
    OperationResponseDto virer(VirementDto dto);
    List<OperationResponseDto> findByCompte(Long compteId);
}
