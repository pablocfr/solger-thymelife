package com.solger.service.impl;

import com.solger.entity.InventarioEntity;
import com.solger.repository.InventarioRepository;
import com.solger.service.InventarioService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class InventarioServiceImpl implements InventarioService {

    @Autowired
    private InventarioRepository inventarioRepository;

    @Override
    public void registrarItem(InventarioEntity item) {
        inventarioRepository.save(item);
    }

    @Override
    public void eliminarItem(Integer id) {
        inventarioRepository.deleteById(id);
    }

    @Override
    public List<InventarioEntity> listarInventario() {
        return inventarioRepository.findAll();
    }

    @Override
    public InventarioEntity obtenerItemPorId(Integer id) {
        return inventarioRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Item no encontrado con ID: " + id));
    }
}
