package com.devsu.hackerearth.backend.account.service;

import java.util.Date;
import java.util.List;
import java.util.stream.Collectors;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.devsu.hackerearth.backend.account.model.*;

import com.devsu.hackerearth.backend.account.model.dto.BankStatementDto;
import com.devsu.hackerearth.backend.account.model.dto.TransactionDto;
import com.devsu.hackerearth.backend.account.model.mapper.TransactionMapper;
import com.devsu.hackerearth.backend.account.repository.TransactionRepository;
import com.devsu.hackerearth.backend.account.repository.AccountRepository;

import com.devsu.hackerearth.backend.account.exception.BadRequestException;
import com.devsu.hackerearth.backend.account.exception.ResourceNotFoundException;

@Service
@Transactional
public class TransactionServiceImpl implements TransactionService {

    private final TransactionRepository transactionRepository;
    private final AccountRepository accountRepository;
    private final TransactionMapper transactionMapper;

    public TransactionServiceImpl(TransactionRepository transactionRepository, AccountRepository accountRepository,
            TransactionMapper transactionMapper) {
        this.transactionRepository = transactionRepository;
        this.accountRepository = accountRepository;
        this.transactionMapper = transactionMapper;
    }

    @Override
    @Transactional(readOnly = true)
    public List<TransactionDto> getAll() {
        // Get all transactions
        List<Transaction> transactions = transactionRepository.findAll();

        if (transactions.isEmpty()) {
            throw new ResourceNotFoundException("No accounts found");
        }

        return transactions.stream().map(trans -> {
            TransactionDto transaction = transactionMapper.toDto(trans);
            return transaction;
        }).collect(Collectors.toList());
    }

    @Override
    @Transactional(readOnly = true)
    public TransactionDto getById(Long id) {
        // Get transactions by id
        Transaction transaction = transactionRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("The account with id does not exist: " + id));
        return transactionMapper.toDto(transaction);
    }

    @Override
    public TransactionDto create(TransactionDto transactionDto) {
        // Create transaction
        Account account = accountRepository.findById(transactionDto.getAccountId())
                .orElseThrow(() -> new ResourceNotFoundException("Account not found"));
        validar(account);

        // Obtiene el ultima ultima transaccion el saldo actual si no existen
        // transacciones toma el saldo inicial de la cuenta
        double currentBalance = transactionRepository.findTopByAccount_IdOrderByDateDesc(account.getId())
                .map(Transaction::getBalance).orElse(account.getInitialAmount());

        double amount = transactionDto.getAmount();

        // amount puede ser negativo o positivo
        double newBalance = currentBalance + amount;

        if (newBalance < 0) {
            throw new BadRequestException("Insufficient balance");
        }

        Transaction transaction = new Transaction();
        // No uso la fecha del dto
        transaction.setDate(new Date());
        transaction.setType(transactionDto.getType());
        transaction.setAmount(amount);
        transaction.setBalance(newBalance);
        transaction.setAccount(account);

        transactionRepository.save(transaction);

        return transactionMapper.toDto(transaction);

    }

    @Override
    @Transactional(readOnly = true)
    public List<BankStatementDto> getAllByAccountClientIdAndDateBetween(Long clientId, Date dateTransactionStart,
            Date dateTransactionEnd) {
        // Report
        return transactionRepository.getAllByAccountClientIdAndDateBetween(clientId, dateTransactionStart,
                dateTransactionEnd);
    }

    @Override
    public TransactionDto getLastByAccountId(Long accountId) {
        // If you need it
        return null;
    }

    private void validar(Account account) {
        if (!account.isActive()) {
            throw new BadRequestException("Account not active");
        }
    }
}
