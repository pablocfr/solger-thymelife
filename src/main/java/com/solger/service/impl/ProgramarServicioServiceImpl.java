package com.solger.service.impl;

import com.solger.entity.DetalleServicioEntity;
import com.solger.entity.OrdenServicioEntity;
import com.solger.entity.ProgramarServicioEntity;
import com.solger.repository.ProgramarServicioRepository;
import com.solger.service.ProgramarServicioService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class ProgramarServicioServiceImpl implements ProgramarServicioService {

    @Autowired
    private ProgramarServicioRepository repository;

    @Override
    public void programarServicio(DetalleServicioEntity detalleServicio) {

        ProgramarServicioEntity programacion = new ProgramarServicioEntity();
        programacion.setDetalleServicio(detalleServicio);
        programacion.setFecha(detalleServicio.getFechaRealizacion());
        programacion.setEstadoServicio("Pendiente");

        repository.save(programacion);
    }

    @Override
    public void cancelarProgramacion(String estado) {

    }

    @Override
    public ProgramarServicioEntity obtenerServicioPorId(Integer id) {
        return null;
    }

    @Override
    public List<ProgramarServicioEntity> listarProgramacionServicios() {
        return repository.findAll();
    }

    @Override
    public List<ProgramarServicioEntity> listarProgramacionPorFecha(String fecha) {
        return List.of();
    }
}
