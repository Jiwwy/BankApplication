package com.devsu.hackerearth.backend.client;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.mockito.Mockito.*;

import java.util.Optional;

import org.junit.jupiter.api.Test;
import org.mockito.Mockito;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;

import com.devsu.hackerearth.backend.client.controller.ClientController;
import com.devsu.hackerearth.backend.client.exception.ResourceNotFoundException;
import com.devsu.hackerearth.backend.client.model.Client;
import com.devsu.hackerearth.backend.client.model.dto.ClientDto;
import com.devsu.hackerearth.backend.client.repository.ClientRepository;
import com.devsu.hackerearth.backend.client.service.ClientService;
import com.devsu.hackerearth.backend.client.service.ClientServiceImpl;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

@SpringBootTest
public class sampleTest {

	private ClientService clientService = mock(ClientService.class);
	private ClientController clientController = new ClientController(clientService);
    private static final Logger log = LoggerFactory.getLogger(ClientApplicationTests.class);


    @Test
	void deleteAccountNotFoundTest() {
		log.info("Ejecutando prueba cliente deleteAccountNotFoundTest...");

		ClientRepository mockRepo = Mockito.mock(ClientRepository.class);
		when(mockRepo.findById(99L)).thenReturn(Optional.empty());

		ClientServiceImpl service = new ClientServiceImpl(mockRepo, null);
		assertThrows(ResourceNotFoundException.class, () -> service.deleteById(99L));

		verify(mockRepo, never()).delete(any());
		log.info("Prueba completada cliente con éxito");
	}
    
    @Test
    void createClientTest() {
        // Arrange
        ClientDto newClient = new ClientDto(10L, "Dni", "Name", "Password", "Gender", 1, "Address", "9999999999", true);
        ClientDto createdClient = new ClientDto(10L, "Dni", "Name", "Password", "Gender", 1, "Address", "9999999999", true);
        when(clientService.create(newClient)).thenReturn(createdClient);

        // Act
        ResponseEntity<ClientDto> response = clientController.create(newClient);

        // Assert
        assertEquals(HttpStatus.CREATED, response.getStatusCode());
        assertEquals(createdClient, response.getBody());
    }

    
}
