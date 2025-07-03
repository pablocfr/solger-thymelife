package com.solger.service;

import com.solger.entity.UsuarioEntity;

import java.util.List;

public interface UsuarioService {

    void registrarUsuario(String nombre, String username, String password, String role, String correo);
    boolean validarUsuario(String username, String password);
    void cambiarContrasena(String username, String newPassword);
    boolean usuarioExiste(String username);

    String obtenerRolUsuario(String username);
    void actualizarRolUsuario(String username, String newRole);

    void eliminarUsuario(Integer id);
    List<UsuarioEntity> listarUsuariosPorRol();
    List<UsuarioEntity> listarUsuarios();
    void obtenerUsuarioPorId(Integer id);

    UsuarioEntity login(String username, String password);
}
