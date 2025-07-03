package com.solger.service;

import com.solger.entity.DetalleServicioEntity;

import java.util.Date;
import java.util.List;

// Interfaz para la lógica de negocio relacionada con los detalles de servicio
public interface DetalleServicioService {

    // Registra un nuevo detalle de servicio
    void registrarDetalleServicio(DetalleServicioEntity detalle);

    void actualizarDetalleServicio(DetalleServicioEntity detalle);
    // Lista todos los detalles de servicio
    List<DetalleServicioEntity> listarDetallesServicio();

    // Obtiene un detalle de servicio por su ID
    DetalleServicioEntity obtenerDetallePorId(Integer id);

    // Elimina un detalle de servicio por su ID
    void eliminarDetalleServicio(Integer id);

    // Obtiene todos los detalles de servicio con estado 'Vencido'
    List<DetalleServicioEntity> obtenerDetalleServiciosVencidos();

    // Obtiene todos los detalles de servicio con estado 'Pendiente'
    List<DetalleServicioEntity> obtenerDetalleServiciosPendientes();

    // Obtiene todos los detalles de servicio con estado 'En Progreso'
    List<DetalleServicioEntity> obtenerDetalleServiciosEnProgreso();

    // Actualiza el estado de un detalle de servicio por su ID
    void actualizarEstado(Integer id, String estado);

    List<DetalleServicioEntity> filtrarEntreFechaVencimiento(Date fechaInicio, Date fechaFin);

    void actualizarServicioVencidos();
}
