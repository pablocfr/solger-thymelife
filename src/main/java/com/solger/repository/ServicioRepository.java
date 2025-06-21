package com.solger.repository;

import com.solger.entity.ServicioEntity;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

import java.util.List;

public interface ServicioRepository extends JpaRepository<ServicioEntity, Integer> {

    @Query("SELECT s FROM ServicioEntity s WHERE s.estado = 'Vencido'")
    List<ServicioEntity> obtenerServiciosVencidos();

}
