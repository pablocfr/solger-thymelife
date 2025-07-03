package com.solger.repository;

import com.solger.entity.UsuarioEntity;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface UsuarioRepository extends JpaRepository<UsuarioEntity, Integer> {

    List<UsuarioEntity> findByRol(String rol);

    UsuarioEntity findByUsernameAndPassword(String username, String password);

}
