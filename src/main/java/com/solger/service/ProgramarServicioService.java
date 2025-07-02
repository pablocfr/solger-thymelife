package com.solger.service;

import com.solger.entity.DetalleServicioEntity;
import com.solger.entity.ProgramarServicioEntity;

import java.util.Date;
import java.util.List;

public interface ProgramarServicioService {
    // Aquí puedes definir los métodos que necesites para el servicio de programación de servicios
    // Por ejemplo:
    ProgramarServicioEntity  programarServicio(DetalleServicioEntity detalleServicio);
    void cancelarProgramacion(Integer id);
    void actualizarProgramacion(ProgramarServicioEntity programarServicio);
    ProgramarServicioEntity obtenerServicioPorId(Integer id);
    List<ProgramarServicioEntity> listarProgramacionServicios();
    List<ProgramarServicioEntity> listarProgramacionPorFecha(Date fechainicio, Date fechafin);

}
