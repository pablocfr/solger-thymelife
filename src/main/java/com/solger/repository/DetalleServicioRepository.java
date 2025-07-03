package com.solger.repository;

import com.solger.entity.DetalleServicioEntity;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.transaction.annotation.Transactional;

import java.util.Date;
import java.util.List;

// Repositorio para operaciones CRUD y consultas personalizadas sobre DetalleServicioEntity
public interface DetalleServicioRepository extends JpaRepository<DetalleServicioEntity, Integer> {

    // Obtiene todos los detalles de servicio cuyo estado es 'Vencido'
    @Query("SELECT s FROM DetalleServicioEntity s WHERE s.estadoServicio = 'Vencido'")
    List<DetalleServicioEntity> obtenerDetalleServiciosVencidos();

    // Obtiene todos los detalles de servicio cuyo estado es 'Pendiente'
    @Query("SELECT s FROM DetalleServicioEntity s WHERE s.estadoServicio = 'Pendiente'")
    List<DetalleServicioEntity> obtenerDetalleServiciosPendientes();

    // Obtiene todos los detalles de servicio cuyo estado es 'Pendiente'
    @Query("SELECT s FROM DetalleServicioEntity s WHERE s.estadoServicio = 'En Progreso'")
    List<DetalleServicioEntity> obtenerDetalleServiciosEnProgreso();

    // Actualiza el estado de un detalle de servicio según su ID
    @Modifying
    @Transactional
    @Query("UPDATE DetalleServicioEntity d SET d.estadoServicio = :estado WHERE d.idDetalleServicio = :id")
    void actualizarEstado(@Param("id") Integer id, @Param("estado") String estado);

    List<DetalleServicioEntity> findByFechaVencimientoBetween(Date fechaInicio, Date fechaFin);

}
