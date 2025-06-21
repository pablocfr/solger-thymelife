package com.solger.service;

import com.solger.entity.ClienteEntity;

import java.util.List;

public interface ClienteService {

    void registrarCliente(ClienteEntity cliente);
    void eliminarCliente(Integer id);
    ClienteEntity obtenerClientePorId(Integer id);
    List<ClienteEntity> listarClientes();
    ClienteEntity obtenerClientePorDistrito(String distrito);

}
