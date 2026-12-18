package com.example.proxibanque.service;

import com.example.proxibanque.dto.CompteCreateDto;
import com.example.proxibanque.dto.CompteResponseDto;

import java.util.List;

public interface CompteService {
    CompteResponseDto create(Long clientId, CompteCreateDto dto);
    List<CompteResponseDto> findByClient(Long clientId);
    CompteResponseDto findById(Long id);
}
