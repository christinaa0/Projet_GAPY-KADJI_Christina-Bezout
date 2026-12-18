package com.example.proxibanque.mapper;

import com.example.proxibanque.dto.OperationResponseDto;
import com.example.proxibanque.entity.Operation;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;

@Mapper(componentModel = "spring")
public interface OperationMapper {
    @Mapping(target = "compteSourceId", source = "compteSource.id")
    @Mapping(target = "compteDestinationId", source = "compteDestination.id")
    OperationResponseDto toResponseDto(Operation operation);
}
