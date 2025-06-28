package com.solger.service;

import com.solger.entity.ServicioEntity;

import java.util.List;

public interface ProgramarServicioService {
    // Aquí puedes definir los métodos que necesites para el servicio de programación de servicios
    // Por ejemplo:
    void programarServicio(ServicioEntity servicio);
    void cancelarProgramacion(Integer id);
    ServicioEntity obtenerServicioPorId(Integer id);
    List<ServicioEntity> listarProgramacionServicios();
    List<ServicioEntity> listarProgramacionPorFecha(String fecha);
}
