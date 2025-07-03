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
    public void registrarUsuario(String nombre, String username, String password, String role, String correo) {
        UsuarioEntity usuario = new UsuarioEntity();
        usuario.setNombre(nombre);
        usuario.setUsername(username);
        usuario.setPassword(password);
        usuario.setRol(role);
        usuario.setCorreo(correo);
        usuarioRepository.save(usuario);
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
    public String obtenerRolUsuario(String username) {
        return "";
    }

    @Override
    public void actualizarRolUsuario(String username, String newRole) {

    }

    @Override
    public void eliminarUsuario(Integer id) {
        usuarioRepository.deleteById(id);
    }

    @Override
    public List<UsuarioEntity> listarUsuariosPorRol() {
        return usuarioRepository.findByRol("Técnico");
    }

    @Override
    public List<UsuarioEntity> listarUsuarios() {
        return usuarioRepository.findAll();
    }

    @Override
    public void obtenerUsuarioPorId(Integer id) {
        usuarioRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Usuario no encontrado con ID: " + id));
    }

    @Override
    public UsuarioEntity login(String username, String password) {
        return usuarioRepository.findByUsernameAndPassword(username, password);
    }
}
