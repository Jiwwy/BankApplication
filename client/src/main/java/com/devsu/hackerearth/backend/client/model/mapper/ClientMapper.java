package com.devsu.hackerearth.backend.client.model.mapper;

import org.mapstruct.Mapper;
import org.mapstruct.Mapping;

import com.devsu.hackerearth.backend.client.model.Client;
import com.devsu.hackerearth.backend.client.model.dto.ClientDto;

@Mapper(componentModel = "spring")
public interface ClientMapper {
    
    ClientDto toDto(Client client);

    Client toEntity(ClientDto dto);
}
