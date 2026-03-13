package com.devsu.hackerearth.backend.account;

import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.junit.jupiter.MockitoExtension;
import static org.mockito.Mockito.*;

import java.util.Optional;

import org.mockito.InjectMocks;
import org.mockito.Mock;

import com.devsu.hackerearth.backend.account.repository.*;
import com.devsu.hackerearth.backend.account.service.*;
import com.devsu.hackerearth.backend.account.model.*;
import com.devsu.hackerearth.backend.account.model.dto.TransactionDto;
import static org.junit.jupiter.api.Assertions.*;

@ExtendWith(MockitoExtension.class)
class TransactionServiceTest {

    @Mock
    private AccountRepository accountRepository;

    @Mock
    private TransactionRepository transactionRepository;

    @InjectMocks
    private TransactionServiceImpl transactionService;

    void createTransacition(){

        TransactionDto dto = new TransactionDto(1l, null, null, 50 ,0 , 1L);
        Account ac = new Account();
        ac.setId(1L);
        ac.setInitialAmount(100.00);
        
        Transaction lastTransaction = new Transaction();
        lastTransaction.setBalance(100.00);

        when(accountRepository.findById(1L)).thenReturn(Optional.of(ac));
        when(transactionRepository.findTopByAccount_IdOrderByDateDesc(1L)).thenReturn(Optional.of(lastTransaction));

        when(transactionRepository.save(any(Transaction.class))).thenAnswer(i -> i.getArguments()[0]);

        TransactionDto result = transactionService.create(dto);

        assertNotNull(result);
        assertEquals(150, result.getBalance());
    }

}