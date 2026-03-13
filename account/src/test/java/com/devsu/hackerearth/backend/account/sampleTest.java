package com.devsu.hackerearth.backend.account;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.mockito.Mockito.*;

import java.util.Optional;

import org.junit.jupiter.api.Test;
import org.mockito.Mockito;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import com.devsu.hackerearth.backend.account.controller.AccountController;
import com.devsu.hackerearth.backend.account.exception.ResourceNotFoundException;
import com.devsu.hackerearth.backend.account.model.dto.AccountDto;
import com.devsu.hackerearth.backend.account.model.dto.BankStatementDto;
import com.devsu.hackerearth.backend.account.repository.AccountRepository;
import com.devsu.hackerearth.backend.account.repository.TransactionRepository;
import com.devsu.hackerearth.backend.account.service.AccountService;
import com.devsu.hackerearth.backend.account.service.AccountServiceImpl;
import com.devsu.hackerearth.backend.account.service.TransactionService;
import com.devsu.hackerearth.backend.account.service.TransactionServiceImpl;

import static org.junit.jupiter.api.Assertions.assertThrows;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import static org.junit.jupiter.api.Assertions.*;

import java.util.*;

import org.junit.jupiter.api.extension.ExtendWith;

import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

@SpringBootTest
@ExtendWith(MockitoExtension.class)
public class sampleTest {

	@Mock
	private TransactionRepository transactionRepository;

	@InjectMocks
	private TransactionServiceImpl transactionService;

	private AccountService accountService = mock(AccountService.class);
	private AccountController accountController = new AccountController(accountService);
	private static final Logger log = LoggerFactory.getLogger(AccountApplicationTests.class);

	@Test
	void createAccountTest() {
		// Arrange
		AccountDto newAccount = new AccountDto(1L, "number", "savings", 0.00, true, 1L);
		AccountDto createdAccount = new AccountDto(1L, "number", "savings", 0.00, true, 1L);
		when(accountService.create(newAccount)).thenReturn(createdAccount);

		// Act
		ResponseEntity<AccountDto> response = accountController.create(newAccount);

		// Assert
		assertEquals(HttpStatus.CREATED, response.getStatusCode());
		assertEquals(createdAccount, response.getBody());
	}

	@Test
	void deleteAccountNotFoundTest() {
		log.info("Ejecutando prueba deleteAccountNotFoundTest...");

		AccountRepository mockRepo = Mockito.mock(AccountRepository.class);
		when(mockRepo.findById(99L)).thenReturn(Optional.empty());

		AccountServiceImpl service = new AccountServiceImpl(mockRepo, null);
		assertThrows(ResourceNotFoundException.class, () -> service.deleteById(99L));

		verify(mockRepo, never()).delete(any());
		log.info("Prueba completada con éxito");
	}

	@Test
void findBankStatementByClientIdAndDateRangeTest() {

    Long clientId = 1L;

    Date start = new Date();
    Date end = new Date();

    List<BankStatementDto> report = List.of(
            new BankStatementDto(
                    new Date(),
                    "Jose Lema",
                    "478758",
                    "Savings",
                    1000,
                    true,
                    "DEBIT",
                    -200,
                    800));

    when(transactionRepository.getAllByAccountClientIdAndDateBetween(
            anyLong(),
            any(Date.class),
            any(Date.class)))
            .thenReturn(report);

    List<BankStatementDto> result =
            transactionService.getAllByAccountClientIdAndDateBetween(clientId, start, end);

    assertNotNull(result);
    assertEquals(1, result.size());
    assertEquals("478758", result.get(0).getAccountNumber());

    verify(transactionRepository)
            .getAllByAccountClientIdAndDateBetween(
                    anyLong(),
                    any(Date.class),
                    any(Date.class));

    log.info("Prueba reporte con éxito");
}
}
