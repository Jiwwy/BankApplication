package com.devsu.hackerearth.backend.account.model.mapper;

import org.mapstruct.Mapper;
import org.mapstruct.Mapping;

import com.devsu.hackerearth.backend.account.model.Account;
import com.devsu.hackerearth.backend.account.model.dto.AccountDto;

@Mapper(componentModel = "spring")
public interface AccountMapper {

    AccountDto toDto(Account account);
    
    @Mapping(target = "transactions", ignore = true)
    Account toEntity(AccountDto dto);

}