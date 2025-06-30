package com.solger.service.impl;

import com.solger.entity.DetalleServicioEntity;
import com.solger.repository.DetalleServicioRepository;
import com.solger.service.DetalleServicioService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
public class DetalleServicioImpl implements DetalleServicioService {

    @Autowired
    private DetalleServicioRepository repository;

    @Override
    public void registrarDetalleServicio(DetalleServicioEntity detalle) {
        repository.save(detalle);
    }

    @Override
    public List<DetalleServicioEntity> listarDetallesServicio() {
        return repository.findAll();
    }

    @Override
    public DetalleServicioEntity obtenerDetallePorId(Integer id) {
        return repository.findById(id).orElseThrow(()-> new RuntimeException("No se encontro el detalle"));
    }

    @Override
    public void eliminarDetalleServicio(Integer id) {
        repository.deleteById(id);
    }

    @Override
    public List<DetalleServicioEntity> obtenerDetalleServiciosVencidos() {
        return repository.obtenerDetalleServiciosVencidos();
    }

    @Override
    public List<DetalleServicioEntity> obtenerDetalleServiciosPendientes() {
        return repository.obtenerDetalleServiciosPendientes();
    }

    @Transactional
    @Override
    public void actualizarEstado(Integer id, String estado) {
        repository.actualizarEstado(id, estado);
    }
}
