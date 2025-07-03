package com.solger.service;

import com.solger.entity.DetalleServicioEntity;
import com.solger.entity.NotificacionEntity;

import java.util.List;

public interface NotificacionService {

    void generarNotificacion(List<DetalleServicioEntity> detalles);
    void cambiarEstadoNotificacion(Integer id, String estado);
    List<NotificacionEntity> listarNotificaciones();
    List<NotificacionEntity> listarNotificacionesPorEstado();

}
