package com.solger.service.impl;

import com.solger.entity.DetalleServicioEntity;
import com.solger.entity.PagoEntity;
import com.solger.entity.ProgramarServicioEntity;
import com.solger.repository.PagoRepository;
import com.solger.repository.ProgramarServicioRepository;
import com.solger.service.DetalleServicioService;
import com.solger.service.PagoService;
import com.solger.service.ProgramarServicioService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class PagoServiceImpl implements PagoService {

    @Autowired
    private PagoRepository repository;

    @Override
    public void registrarPago(ProgramarServicioEntity programado) {

        PagoEntity pago = new PagoEntity();
        pago.setProgramarServicio(programado);
        pago.setMonto(programado.getDetalleServicio().getPago());
        pago.setEstado("Pendiente");
        pago.setMontoAdicional(0.0);
        pago.setTotalPago(pago.getMonto() + pago.getMontoAdicional());
        repository.save(pago);
    }

    @Override
    public void actualizarPago(PagoEntity pago) {
        PagoEntity pagoActualizado = repository.findById(pago.getIdPago())
                .orElseThrow(() -> new RuntimeException("Pago no encontrado"));

        pagoActualizado.setMonto(pago.getMonto());
        pagoActualizado.setMontoAdicional(pago.getMontoAdicional());
        pagoActualizado.setTotalPago(pago.getMonto() + pago.getMontoAdicional());
        pagoActualizado.setFechaPago(pago.getFechaPago());
        pagoActualizado.setMetodoPago(pago.getMetodoPago());
        pagoActualizado.setEstado(pago.getEstado());
        pagoActualizado.setObservaciones(pago.getObservaciones());

        repository.save(pagoActualizado);

    }

    @Override
    public void eliminarPago(Integer id) {
        repository.deleteById(id);
    }

    @Override
    public PagoEntity obtenerPagoPorId(Integer id) {

        return repository.findById(id).orElseThrow(() -> new RuntimeException("Pago no encontrado"));
    }

    @Override
    public PagoEntity obtenerPagoPorCliente(Integer idServicio) {
        return null;
    }

    @Override
    public List<PagoEntity> listarPagos() {

        return repository.findAll();
    }

    @Override
    public Double calcularTotalPago(PagoEntity pago) {
        return pago.getMonto() + pago.getMontoAdicional();
    }

    @Override
    public List<PagoEntity> obtenerPagosDelMesActual() {
        return repository.obtenerPagosDelMesActual();
    }

    @Override
    public List<PagoEntity> obtenerPagosDelAnioActual() {
        return repository.obtenerPagosDelAnioActual();
    }

    @Override
    public List<PagoEntity> obtenerPagosPorMesYAnio(int mes, int anio) {
        return repository.obtenerPagosPorMesYAnio(mes, anio);
    }
}
