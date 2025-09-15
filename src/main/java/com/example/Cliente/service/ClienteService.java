package com.example.Cliente.service;

import com.example.Cliente.dto.ClienteDTO;
import com.example.Cliente.entity.Cliente;
import com.example.Cliente.repository.ClienteRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class ClienteService {

    @Autowired
    private ClienteRepository clienteRepository;

    public List<ClienteDTO> findAllClientes() {
        return clienteRepository.findAll()
                .stream()
                .map(this::toDTO)
                .toList();
    }

    public Optional<ClienteDTO> findClienteById(Long id) {
        return clienteRepository.findById(id)
                .map(this::toDTO);
    }

    public ClienteDTO saveCliente(Cliente cliente) {
        Cliente clienteSaved = clienteRepository.save(cliente);
        return toDTO(clienteSaved);
    }

    public void deleteCliente(Long id) {
        clienteRepository.deleteById(id);
    }

    public ClienteDTO updateCliente(Long id, Cliente updateCliente) {
        return clienteRepository.findById(id)
                .map(cliente -> {
                    cliente.setNome(updateCliente.getNome());
                    cliente.setEmail(updateCliente.getEmail());
                    cliente.setTelefone(updateCliente.getTelefone());
                    cliente.setEndereco(updateCliente.getEndereco());

                    Cliente clienteSaved = clienteRepository.save(cliente);
                    return toDTO(clienteSaved);
                }).orElseThrow(() -> new RuntimeException("Cliente não existe"));
    }

    private ClienteDTO toDTO(Cliente cliente) {
        return new ClienteDTO(
                cliente.getId(),
                cliente.getNome(),
                cliente.getEmail(),
                cliente.getEndereco(),
                cliente.getTelefone()
        );
    }
}
