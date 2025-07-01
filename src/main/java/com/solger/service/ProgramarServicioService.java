package com.solger.service;

import com.solger.entity.DetalleServicioEntity;
import com.solger.entity.ProgramarServicioEntity;

import java.util.List;

public interface ProgramarServicioService {
    // Aquí puedes definir los métodos que necesites para el servicio de programación de servicios
    // Por ejemplo:
    void programarServicio(DetalleServicioEntity detalleServicio);
    void cancelarProgramacion(String estado);
    ProgramarServicioEntity obtenerServicioPorId(Integer id);
    List<ProgramarServicioEntity> listarProgramacionServicios();
    List<ProgramarServicioEntity> listarProgramacionPorFecha(String fecha);
}
