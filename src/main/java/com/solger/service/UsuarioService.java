package com.solger.service;

import com.solger.entity.UsuarioEntity;

import java.util.List;

public interface UsuarioService {

    void registrarUsuario(String username, String password, String role);
    boolean validarUsuario(String username, String password);
    void cambiarContrasena(String username, String newPassword);
    boolean usuarioExiste(String username);
    void eliminarUsuario(String username);
    String obtenerRolUsuario(String username);
    void actualizarRolUsuario(String username, String newRole);
    List<UsuarioEntity> listarUsuarios();
}
