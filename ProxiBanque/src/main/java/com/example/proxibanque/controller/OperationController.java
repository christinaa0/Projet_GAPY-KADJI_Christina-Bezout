package com.example.proxibanque.controller;

import com.example.proxibanque.dto.MontantDto;
import com.example.proxibanque.dto.OperationResponseDto;
import com.example.proxibanque.dto.VirementDto;
import com.example.proxibanque.service.OperationService;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.ResponseStatus;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequestMapping("/api")
public class OperationController {
    private final OperationService operationService;

    public OperationController(OperationService operationService) {
        this.operationService = operationService;
    }

    @PostMapping("/comptes/{compteId}/credit")
    @ResponseStatus(HttpStatus.CREATED)
    public OperationResponseDto crediter(
        @PathVariable Long compteId,
        @Valid @RequestBody MontantDto dto
    ) {
        return operationService.crediter(compteId, dto);
    }

    @PostMapping("/comptes/{compteId}/debit")
    @ResponseStatus(HttpStatus.CREATED)
    public OperationResponseDto debiter(
        @PathVariable Long compteId,
        @Valid @RequestBody MontantDto dto
    ) {
        return operationService.debiter(compteId, dto);
    }

    @PostMapping("/virements")
    @ResponseStatus(HttpStatus.CREATED)
    public OperationResponseDto virer(@Valid @RequestBody VirementDto dto) {
        return operationService.virer(dto);
    }

    @GetMapping("/comptes/{compteId}/operations")
    public List<OperationResponseDto> findByCompte(@PathVariable Long compteId) {
        return operationService.findByCompte(compteId);
    }
}
