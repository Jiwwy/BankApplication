package com.devsu.hackerearth.backend.account.model.mapper;

import org.mapstruct.Mapper;
import org.mapstruct.Mapping;

import com.devsu.hackerearth.backend.account.model.dto.TransactionDto;
import com.devsu.hackerearth.backend.account.model.Transaction;

@Mapper(componentModel = "spring")
public interface TransactionMapper {

    @Mapping(source = "account.id", target = "accountId")
    TransactionDto toDto(Transaction transation);

    @Mapping(source = "accountId", target = "account.id")
    Transaction toEntity(TransactionDto dto);

}