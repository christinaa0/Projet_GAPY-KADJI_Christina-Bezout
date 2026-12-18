package com.example.proxibanque.service;

import com.example.proxibanque.dto.ClientCreateDto;
import com.example.proxibanque.dto.ClientResponseDto;
import com.example.proxibanque.dto.ClientUpdateDto;

import java.util.List;

public interface ClientService {
    ClientResponseDto create(ClientCreateDto dto);
    List<ClientResponseDto> findAll();
    ClientResponseDto findById(Long id);
    ClientResponseDto update(Long id, ClientUpdateDto dto);
    void delete(Long id);
}
