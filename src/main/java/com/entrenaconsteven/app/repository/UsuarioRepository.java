package com.entrenaconsteven.app.repository;

import com.entrenaconsteven.app.model.Usuario;
import org.springframework.data.jpa.repository.JpaRepository;

public interface UsuarioRepository extends JpaRepository<Usuario, Long> {

}