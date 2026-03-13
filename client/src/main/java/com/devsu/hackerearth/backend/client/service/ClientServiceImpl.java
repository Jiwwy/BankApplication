package com.devsu.hackerearth.backend.client.service;

import java.util.List;
import java.util.stream.Collectors;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.devsu.hackerearth.backend.client.exception.ResourceNotFoundException;
import com.devsu.hackerearth.backend.client.model.Client;
import com.devsu.hackerearth.backend.client.model.dto.ClientDto;
import com.devsu.hackerearth.backend.client.model.dto.PartialClientDto;
import com.devsu.hackerearth.backend.client.model.mapper.ClientMapper;
import com.devsu.hackerearth.backend.client.repository.ClientRepository;

@Service
@Transactional
public class ClientServiceImpl implements ClientService {

	private final ClientRepository clientRepository;
	private final ClientMapper clientMapper;

	public ClientServiceImpl(ClientRepository clientRepository, ClientMapper clientMapper) {
		this.clientRepository = clientRepository;
		this.clientMapper = clientMapper;
	}

	@Override
	@Transactional(readOnly = true)
	public List<ClientDto> getAll() {
		// Get all clients

		List<Client> clients = clientRepository.findAll();

		if (clients.isEmpty()) {
			throw new ResourceNotFoundException("No clients found");
		}

		return clients.stream().map(cl -> {
			ClientDto client = clientMapper.toDto(cl);
			return client;
		}).collect(Collectors.toList());
	}

	@Override
	@Transactional(readOnly = true)
	public ClientDto getById(Long id) {
		// Get clients by id
		Client cliente = clientRepository.findById(id)
				.orElseThrow(() -> new ResourceNotFoundException("The client with id does not exist: " + id));
		return clientMapper.toDto(cliente);
	}

	@Override
	public ClientDto create(ClientDto clientDto) {
		// Create client
		Client client = clientMapper.toEntity(clientDto);
		clientRepository.save(client);
		return clientMapper.toDto(client);
	}

	@Override
	public ClientDto update(ClientDto clientDto) {
		// Update client
		Client client = clientRepository.findById(clientDto.getId())
				.orElseThrow(() -> new ResourceNotFoundException("Client not found"));

		client.setDni(clientDto.getDni());
		client.setName(clientDto.getName());
		client.setPassword(clientDto.getPassword());
		client.setGender(clientDto.getGender());
		client.setAge(clientDto.getAge());
		client.setAddress(clientDto.getAddress());
		client.setPhone(clientDto.getPhone());
		client.setActive(clientDto.isActive());

		Client updateClient = clientRepository.save(client);

		return clientMapper.toDto(updateClient);
	}

	@Override
	public ClientDto partialUpdate(Long id, PartialClientDto partialClientDto) {
		// Partial update account
		Client client = clientRepository.findById(id)
		.orElseThrow(() -> new ResourceNotFoundException("The client with id does not exist: " + id));

		client.setActive(partialClientDto.isActive());

		Client updateClient = clientRepository.save(client);

		return clientMapper.toDto(updateClient);
	}

	@Override
	public void deleteById(Long id) {
		// Delete client
		Client client = clientRepository.findById(id)
				.orElseThrow(() -> new ResourceNotFoundException("Client not found"));

		clientRepository.delete(client);
	}
}
