package com.solger.repository;

import com.solger.entity.ClienteEntity;
import com.solger.entity.DistritoEntity;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface ClienteRepository extends JpaRepository<ClienteEntity, Integer> {

    List<ClienteEntity> findByEstadoTrue();
    // Consulta todos los clientes por distrito usando JPQL
    List<ClienteEntity> findByDistritoId(Integer distrito);

}
