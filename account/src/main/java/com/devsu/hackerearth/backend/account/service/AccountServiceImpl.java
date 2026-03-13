package com.devsu.hackerearth.backend.account.service;

import java.util.List;
import java.util.stream.Collectors;

import org.springframework.transaction.annotation.Transactional;

import org.springframework.stereotype.Service;

import com.devsu.hackerearth.backend.account.exception.BadRequestException;
import com.devsu.hackerearth.backend.account.exception.ResourceNotFoundException;
import com.devsu.hackerearth.backend.account.model.Account;

import com.devsu.hackerearth.backend.account.model.dto.AccountDto;
import com.devsu.hackerearth.backend.account.model.dto.PartialAccountDto;
import com.devsu.hackerearth.backend.account.model.mapper.AccountMapper;
import com.devsu.hackerearth.backend.account.repository.AccountRepository;

@Service
@Transactional
public class AccountServiceImpl implements AccountService {

    private final AccountRepository accountRepository;
    private final AccountMapper accountMapper;

    public AccountServiceImpl(AccountRepository accountRepository, AccountMapper accountMapper) {
        this.accountRepository = accountRepository;
        this.accountMapper = accountMapper;
    }

    @Override
    @Transactional(readOnly = true)
    public List<AccountDto> getAll() {
        // Get all accounts
        List<Account> accounts = accountRepository.findAll();

        if (accounts.isEmpty()) {
            throw new ResourceNotFoundException("No accounts found");
        }
        return accounts.stream().map(acc -> {
            AccountDto account = accountMapper.toDto(acc);
            return account;
        }).collect(Collectors.toList());
    }

    @Override
    @Transactional(readOnly = true)
    public AccountDto getById(Long id) {
        // Get accounts by id
        Account account = accountRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("The account with id does not exist: " + id));
        return accountMapper.toDto(account);
    }

    @Override
    public AccountDto create(AccountDto accountDto) {
        // Create account.
        validar(accountDto, true);
        Account account = accountMapper.toEntity(accountDto);
        accountRepository.save(account);

        return accountMapper.toDto(account);
    }

    @Override
    public AccountDto update(AccountDto accountDto) {
        // Update account
        validar(accountDto, false);
        Account account = accountRepository.findById(accountDto.getId())
                .orElseThrow(() -> new ResourceNotFoundException(
                        "The account with id does not exist: " + accountDto.getId()));

        account.setNumber(accountDto.getNumber());
        account.setType(accountDto.getType());
        account.setInitialAmount(accountDto.getInitialAmount());
        account.setActive(accountDto.isActive());
        account.setClientId(accountDto.getClientId());

        Account updated = accountRepository.save(account);

        return accountMapper.toDto(updated);
    }

    @Override
    public AccountDto partialUpdate(Long id, PartialAccountDto partialAccountDto) {
        // Partial update account);
        Account account = accountRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("The account with id does not exist: " + id));

        account.setActive(partialAccountDto.isActive());

        Account updatedAccount = accountRepository.save(account);

        return accountMapper.toDto(updatedAccount);
    }

    @Override
    public void deleteById(Long id) {
        // Delete account
        Account account = accountRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Account not found"));
        accountRepository.delete(account);
    }

    private void validar(AccountDto accountDto, boolean isCreate) {

        if (accountDto.getNumber() == null || accountDto.getNumber().isEmpty()) {
            throw new BadRequestException("Account number is required");
        }

        if (isCreate && accountRepository.existsByNumber(accountDto.getNumber())) {
            throw new BadRequestException("Account number already exists");
        }

        if (accountDto.getInitialAmount() == null || accountDto.getInitialAmount() < 0) {
            throw new BadRequestException("Initial amount must be >= 0");
        }

        if (accountDto.getClientId() == null) {
            throw new BadRequestException("The client is mandatory");
        }
    }
}
