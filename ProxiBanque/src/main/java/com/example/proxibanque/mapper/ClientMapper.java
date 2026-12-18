package com.example.proxibanque.mapper;

import com.example.proxibanque.dto.ClientCreateDto;
import com.example.proxibanque.dto.ClientResponseDto;
import com.example.proxibanque.dto.ClientUpdateDto;
import com.example.proxibanque.entity.Client;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.MappingTarget;

@Mapper(componentModel = "spring", uses = CompteMapper.class)
public interface ClientMapper {
    ClientResponseDto toResponseDto(Client client);

    @Mapping(target = "id", ignore = true)
    @Mapping(target = "comptes", ignore = true)
    Client toEntity(ClientCreateDto dto);

    @Mapping(target = "id", ignore = true)
    @Mapping(target = "comptes", ignore = true)
    void updateEntity(ClientUpdateDto dto, @MappingTarget Client client);
}
