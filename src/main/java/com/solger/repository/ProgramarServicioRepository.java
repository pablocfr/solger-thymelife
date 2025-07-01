package com.solger.repository;

import com.solger.entity.PagoEntity;
import com.solger.entity.ProgramarServicioEntity;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDate;
import java.util.List;

public interface ProgramarServicioRepository extends JpaRepository<ProgramarServicioEntity, Integer> {

    @Modifying
    @Transactional
    @Query("UPDATE ProgramarServicioEntity p SET p.estadoServicio = :estado WHERE p.idProgramarServicio = :id")
    void cancelarProgramacion(@Param("estado") String estado, @Param("id") Integer id);

    @Query("SELECT p FROM ProgramarServicioEntity p WHERE p.fecha = :fecha")
    List<ProgramarServicioEntity> getByFechaProgramacion(@Param("fecha") LocalDate fecha);
}
