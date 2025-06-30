package com.solger.service;

import com.solger.entity.OrdenServicioEntity;

import java.util.List;

public interface ProgramarServicioService {
    // Aquí puedes definir los métodos que necesites para el servicio de programación de servicios
    // Por ejemplo:
    void programarServicio(OrdenServicioEntity servicio);
    void cancelarProgramacion(String estado);
    OrdenServicioEntity obtenerServicioPorId(Integer id);
    List<OrdenServicioEntity> listarProgramacionServicios();
    List<OrdenServicioEntity> listarProgramacionPorFecha(String fecha);
}
