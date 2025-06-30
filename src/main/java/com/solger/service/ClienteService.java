package com.solger.service;

import com.solger.entity.ClienteEntity;
import com.solger.entity.DistritoEntity;

import java.util.List;

public interface ClienteService {

    void registrarCliente(ClienteEntity cliente);
    void eliminarCliente(Integer id);
    ClienteEntity obtenerClientePorId(Integer id);
    List<ClienteEntity> listarClientes();
    List<ClienteEntity> obtenerClientePorDistrito(Integer distrito);

}
