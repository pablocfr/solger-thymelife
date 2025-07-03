package com.solger.service.impl;

import com.solger.entity.DetalleServicioEntity;
import com.solger.entity.NotificacionEntity;
import com.solger.repository.DetalleServicioRepository;
import com.solger.service.DetalleServicioService;
import com.solger.service.NotificacionService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.annotation.Lazy;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDate;
import java.time.ZoneId;
import java.util.Date;
import java.util.List;

@Service
public class DetalleServicioImpl implements DetalleServicioService {

    @Autowired
    private DetalleServicioRepository repository;

    @Lazy
    @Autowired
    private NotificacionService notificacionService;

    @Override
    public void registrarDetalleServicio(DetalleServicioEntity detalle) {
        repository.save(detalle);
    }

    @Override
    public void actualizarDetalleServicio(DetalleServicioEntity detalle) {
        DetalleServicioEntity existeDetalle = repository.findById(detalle.getIdDetalleServicio()).orElseThrow();

        if(existeDetalle != null) {
            existeDetalle.setTipoServicio(detalle.getTipoServicio());
            existeDetalle.setEstadoServicio(detalle.getEstadoServicio());
            existeDetalle.setPago(detalle.getPago());
            existeDetalle.setFechaRealizacion(detalle.getFechaRealizacion());
            existeDetalle.setFechaInicioDocumento(detalle.getFechaInicioDocumento());
            existeDetalle.setFechaVencimiento(detalle.getFechaVencimiento());
            existeDetalle.setDescripcion(detalle.getDescripcion());
            existeDetalle.setInformacionAdicional(detalle.getInformacionAdicional());
            repository.save(existeDetalle);
        } else {
            throw new RuntimeException("No se encontro el detalle a actualizar");
        }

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

    @Override
    public List<DetalleServicioEntity> obtenerDetalleServiciosEnProgreso() {
        return repository.obtenerDetalleServiciosEnProgreso();
    }

    @Transactional
    @Override
    public void actualizarEstado(Integer id, String estado) {
        repository.actualizarEstado(id, estado);
    }

    @Override
    public List<DetalleServicioEntity> filtrarEntreFechaVencimiento(Date fechaInicio, Date fechaFin) {
        return repository.findByFechaVencimientoBetween(fechaInicio, fechaFin);
    }

    @Override
    @Transactional
    public void actualizarServicioVencidos() {
        List<DetalleServicioEntity> lista = listarDetallesServicio();
        LocalDate hoy = LocalDate.now();

        for (DetalleServicioEntity detalle : lista) {
            Date fecha = detalle.getFechaVencimiento();
            if (fecha != null) {
                LocalDate fechaVenc = ((java.sql.Date) fecha).toLocalDate(); // <- CORREGIDO
                if (!fechaVenc.isAfter(hoy) && !"Vencido".equals(detalle.getEstadoServicio())) {
                    detalle.setEstadoServicio("Vencido");
                    repository.save(detalle);
                }
            }
        }
    }

}
