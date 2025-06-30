package com.solger.service.impl;

import com.solger.entity.ClienteEntity;
import com.solger.entity.DistritoEntity;
import com.solger.repository.ClienteRepository;
import com.solger.service.ClienteService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.dao.DataIntegrityViolationException;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class ClienteServiceImpl implements ClienteService {

    @Autowired
    private ClienteRepository clienteRepository;

    @Override
    public void registrarCliente(ClienteEntity cliente) {
        clienteRepository.save(cliente);
    }

    @Override
    public void eliminarCliente(Integer id) {
        ClienteEntity cliente = clienteRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Cliente no encontrado"));

        cliente.setEstado(false);
        clienteRepository.save(cliente);
    }

    @Override
    public ClienteEntity obtenerClientePorId(Integer id) {
        return clienteRepository.findById(id).orElse(new ClienteEntity());
    }

    @Override
    public List<ClienteEntity> listarClientes() {
        return clienteRepository.findByEstadoTrue();
    }

    @Override
    public List<ClienteEntity> obtenerClientePorDistrito(Integer distrito) {
        return clienteRepository.findByDistritoId(distrito);
    }
}
