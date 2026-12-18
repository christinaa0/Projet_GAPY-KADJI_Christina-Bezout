package com.example.proxibanque.controller;

import com.example.proxibanque.dto.CompteCreateDto;
import com.example.proxibanque.dto.CompteResponseDto;
import com.example.proxibanque.service.CompteService;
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
public class CompteController {
    private final CompteService compteService;

    public CompteController(CompteService compteService) {
        this.compteService = compteService;
    }

    @PostMapping("/clients/{clientId}/comptes")
    @ResponseStatus(HttpStatus.CREATED)
    public CompteResponseDto create(
        @PathVariable Long clientId,
        @Valid @RequestBody CompteCreateDto dto
    ) {
        return compteService.create(clientId, dto);
    }

    @GetMapping("/clients/{clientId}/comptes")
    public List<CompteResponseDto> findByClient(@PathVariable Long clientId) {
        return compteService.findByClient(clientId);
    }

    @GetMapping("/comptes/{id}")
    public CompteResponseDto findById(@PathVariable Long id) {
        return compteService.findById(id);
    }
}
