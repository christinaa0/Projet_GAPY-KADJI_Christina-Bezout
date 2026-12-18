package com.example.proxibanque.service.impl;

import com.example.proxibanque.dto.ClientCreateDto;
import com.example.proxibanque.dto.ClientResponseDto;
import com.example.proxibanque.dto.ClientUpdateDto;
import com.example.proxibanque.dto.CompteCreateDto;
import com.example.proxibanque.entity.Client;
import com.example.proxibanque.mapper.ClientMapper;
import com.example.proxibanque.mapper.CompteMapper;
import com.example.proxibanque.repository.ClientRepository;
import com.example.proxibanque.repository.CompteRepository;
import com.example.proxibanque.service.ClientService;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.server.ResponseStatusException;

import java.util.List;

@Service
@Transactional
public class ClientServiceImpl implements ClientService {
    private final ClientRepository clientRepository;
    private final CompteRepository compteRepository;
    private final ClientMapper clientMapper;
    private final CompteMapper compteMapper;

    public ClientServiceImpl(
        ClientRepository clientRepository,
        CompteRepository compteRepository,
        ClientMapper clientMapper,
        CompteMapper compteMapper
    ) {
        this.clientRepository = clientRepository;
        this.compteRepository = compteRepository;
        this.clientMapper = clientMapper;
        this.compteMapper = compteMapper;
    }

    @Override
    public ClientResponseDto create(ClientCreateDto dto) {
        Client client = clientMapper.toEntity(dto);

        if (dto.comptes() != null) {
            for (CompteCreateDto compteDto : dto.comptes()) {
                if (compteRepository.existsByNumeroCompte(compteDto.numeroCompte())) {
                    throw new ResponseStatusException(
                        HttpStatus.CONFLICT,
                        "Ce numero de compte existe deja"
                    );
                }
                client.addAccount(compteMapper.toEntity(compteDto));
            }
        }

        return clientMapper.toResponseDto(clientRepository.save(client));
    }

    @Transactional(readOnly = true)
    @Override
    public List<ClientResponseDto> findAll() {
        return clientRepository.findAll()
            .stream()
            .map(clientMapper::toResponseDto)
            .toList();
    }

    @Override
    @Transactional(readOnly = true)
    public ClientResponseDto findById(Long id) {
        return clientMapper.toResponseDto(findClient(id));
    }

    @Override
    public ClientResponseDto update(Long id, ClientUpdateDto dto) {
        Client client = findClient(id);
        clientMapper.updateEntity(dto, client);
        return clientMapper.toResponseDto(clientRepository.save(client));
    }

    @Override
    public void delete(Long id) {
        clientRepository.delete(findClient(id));
    }

    private Client findClient(Long id) {
        return clientRepository.findById(id)
            .orElseThrow(() -> new ResponseStatusException(
                HttpStatus.NOT_FOUND,
                "Client introuvable"
            ));
    }
}
