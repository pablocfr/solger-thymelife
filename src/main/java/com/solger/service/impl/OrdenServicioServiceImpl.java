package com.solger.service.impl;

import com.solger.entity.OrdenServicioEntity;
import com.solger.repository.OrdenServicioRepository;
import com.solger.service.OrdenServicioService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class OrdenServicioServiceImpl implements OrdenServicioService {

    @Autowired
    private OrdenServicioRepository ordenServicioRepository;

    @Override
    public void registrarServicio(OrdenServicioEntity servicio) {
        ordenServicioRepository.save(servicio);
    }

    @Override
    public List<OrdenServicioEntity> listarServicios() {
        return ordenServicioRepository.findAll();
    }

    @Override
    public void eliminarServicio(Integer id) {
        ordenServicioRepository.deleteById(id);
    }

    @Override
    public OrdenServicioEntity obtenerServicioPorId(Integer id) {
        return ordenServicioRepository.findById(id).orElseThrow();
    }

    @Override
    public List<OrdenServicioEntity> listarServiciosPorEstadoPendiente() {
        return List.of();
    }

    @Override
    public List<OrdenServicioEntity> listarServiciosVencidos() {
        return List.of();
    }

    @Override
    public List<OrdenServicioEntity> listarServiciosPorMesAnio(Integer mes, Integer anio) {
        return List.of();
    }
}
