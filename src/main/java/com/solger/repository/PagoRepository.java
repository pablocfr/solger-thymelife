package com.solger.repository;

import com.solger.entity.PagoEntity;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import java.util.List;

public interface PagoRepository extends JpaRepository<PagoEntity, Integer> {


    @Query("SELECT p FROM PagoEntity p WHERE p.programarServicio.detalleServicio.ordenServicio.cliente.idCliente = :idCliente")
    List<PagoEntity> obtenerPagosPorCliente(@Param("idCliente") Integer idCliente);

}
