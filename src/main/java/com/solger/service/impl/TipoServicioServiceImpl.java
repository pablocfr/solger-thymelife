package com.solger.service.impl;

import com.solger.entity.TipoServicioEntity;
import com.solger.repository.TipoServicioRepository;
import com.solger.service.TipoServicioService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class TipoServicioServiceImpl implements TipoServicioService {

    @Autowired
    private TipoServicioRepository tipoServicioRepository;

    @Override
    public List<TipoServicioEntity> listarTipoServicios() {
        return tipoServicioRepository.findAll();
    }

    @Override
    public TipoServicioEntity obtenerTipoServicioPorId(Integer id) {
        return tipoServicioRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Tipo de servicio no encontrado con ID: " + id));
    }
}
