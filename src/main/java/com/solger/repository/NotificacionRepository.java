package com.solger.repository;

import com.solger.entity.ClienteEntity;
import com.solger.entity.DetalleServicioEntity;
import com.solger.entity.NotificacionEntity;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

import java.util.List;

public interface NotificacionRepository extends JpaRepository<NotificacionEntity, Integer> {

    // Consulta todas las notificaciones por estado usando JPQL
    List<NotificacionEntity> findByEstado(String estado);

    boolean existsByDetalleServicioAndTipo(DetalleServicioEntity detalleServicio, String tipo);

}
