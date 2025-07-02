package com.solger.service.impl;

import com.solger.entity.PagoEntity;
import com.solger.entity.ProgramarServicioEntity;
import com.solger.repository.PagoRepository;
import com.solger.service.PagoService;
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
        repository.save(pago);

    }

    @Override
    public void eliminarPago(Integer id) {
        repository.deleteById(id);
    }

    @Override
    public PagoEntity obtenerPagoPorId(Integer id) {
        return null;
    }

    @Override
    public PagoEntity obtenerPagoPorCliente(Integer idServicio) {
        return null;
    }

    @Override
    public List<PagoEntity> listarPagos() {
        return List.of();
    }

    @Override
    public void calcularTotalPago() {

    }
}
