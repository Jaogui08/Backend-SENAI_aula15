package com.projetoCliente.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.projetoCliente.entity.Cliente;
import com.projetoCliente.repository.ClienteRepository;

@Service
public class ClienteService {
	
	private final ClienteRepository clienteRepository;
	
	@Autowired
	public ClienteService(ClienteRepository clienteRepository) {
		this.clienteRepository = clienteRepository;
	}
	
	// Salvar cliente
	public Cliente salvarCliente(Cliente cliente) {
		return clienteRepository.save(cliente);
	}
	
	// Excluir cliente
	public void excluirCliente(Long id) {
		clienteRepository.deleteById(id);
	}
	
	// Consultar todos os cliente
	public List<Cliente> getAllClientes() {
		return clienteRepository.findAll();
	}
	
	//Consultar apenas um cliente
	public Cliente getClienteId(Long id) {
		return clienteRepository.findById(id).orElse(null);
	}
}
