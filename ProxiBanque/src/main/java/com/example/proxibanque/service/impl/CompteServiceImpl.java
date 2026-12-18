package com.example.proxibanque.service.impl;

import com.example.proxibanque.dto.CompteCreateDto;
import com.example.proxibanque.dto.CompteResponseDto;
import com.example.proxibanque.entity.Client;
import com.example.proxibanque.entity.Compte;
import com.example.proxibanque.exception.RessourceIntrouvableException;
import com.example.proxibanque.mapper.CompteMapper;
import com.example.proxibanque.repository.ClientRepository;
import com.example.proxibanque.repository.CompteRepository;
import com.example.proxibanque.service.CompteService;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
@Transactional
public class CompteServiceImpl implements CompteService {
    private final ClientRepository clientRepository;
    private final CompteRepository compteRepository;
    private final CompteMapper compteMapper;

    public CompteServiceImpl(
        ClientRepository clientRepository,
        CompteRepository compteRepository,
        CompteMapper compteMapper
    ) {
        this.clientRepository = clientRepository;
        this.compteRepository = compteRepository;
        this.compteMapper = compteMapper;
    }

    @Override
    public CompteResponseDto create(Long clientId, CompteCreateDto dto) {
        Client client = clientRepository.findById(clientId)
            .orElseThrow(() -> new RessourceIntrouvableException("Client " + clientId + " introuvable"));

        Compte compte = compteMapper.toEntity(dto);
        client.ajouterCompte(compte);

        return compteMapper.toResponseDto(compteRepository.save(compte));
    }

    @Override
    @Transactional(readOnly = true)
    public List<CompteResponseDto> findByClient(Long clientId) {
        if (!clientRepository.existsById(clientId)) {
            throw new RessourceIntrouvableException("Client " + clientId + " introuvable");
        }
        return compteRepository.findByClientId(clientId)
            .stream()
            .map(compteMapper::toResponseDto)
            .toList();
    }

    @Override
    @Transactional(readOnly = true)
    public CompteResponseDto findById(Long id) {
        Compte compte = compteRepository.findById(id)
            .orElseThrow(() -> new RessourceIntrouvableException("Compte " + id + " introuvable"));
        return compteMapper.toResponseDto(compte);
    }
}
