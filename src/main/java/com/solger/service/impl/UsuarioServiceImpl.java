package com.solger.service.impl;

import com.solger.entity.UsuarioEntity;
import com.solger.repository.UsuarioRepository;
import com.solger.service.UsuarioService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
@Service
public class UsuarioServiceImpl implements UsuarioService {

    @Autowired
    private UsuarioRepository usuarioRepository;

    @Override
    public void registrarUsuario(String username, String password, String role) {

    }

    @Override
    public boolean validarUsuario(String username, String password) {
        return false;
    }

    @Override
    public void cambiarContrasena(String username, String newPassword) {

    }

    @Override
    public boolean usuarioExiste(String username) {
        return false;
    }

    @Override
    public void eliminarUsuario(String username) {

    }

    @Override
    public String obtenerRolUsuario(String username) {
        return "";
    }

    @Override
    public void actualizarRolUsuario(String username, String newRole) {

    }

    @Override
    public List<UsuarioEntity> listarUsuarios() {
        return usuarioRepository.findByRol("Técnico");
    }
}
