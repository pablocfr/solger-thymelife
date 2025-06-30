package com.solger.service.impl;

import com.solger.entity.DistritoEntity;
import com.solger.repository.DistritoRepository;
import com.solger.service.DistritoService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class DistritoServiceImpl implements DistritoService {

    @Autowired
    DistritoRepository distritoRepository;

    @Override
    public List<DistritoEntity> listarDistritos() {
        return distritoRepository.findAll();
    }
}
