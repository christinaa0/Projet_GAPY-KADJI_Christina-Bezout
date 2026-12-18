package com.example.proxibanque.mapper;

import com.example.proxibanque.dto.CompteCreateDto;
import com.example.proxibanque.dto.CompteResponseDto;
import com.example.proxibanque.entity.Compte;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;

@Mapper(componentModel = "spring")
public interface CompteMapper {
    CompteResponseDto toResponseDto(Compte compte);

    @Mapping(target = "id", ignore = true)
    @Mapping(target = "client", ignore = true)
    Compte toEntity(CompteCreateDto dto);
}
