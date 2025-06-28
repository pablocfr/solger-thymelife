package com.solger.repository;

import com.solger.entity.ClienteEntity;

import java.util.List;

public interface ClienteRepository {

    // Consulta todos los clientes por distrito usando JPQL
    public List<ClienteEntity> getByDistrito(String distrito);

}
