package com.example.appsemana2.repository;

import com.example.appsemana2.model.Usuario;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

/**
 * Repositorio JPA para la entidad Usuario.
 * Permite acceder a la base de datos y buscar usuarios por email.
 */
public interface UsuarioRepository extends JpaRepository<Usuario, Long> {

    /**
     * Busca un usuario por su correo electrónico.
     * Se usa para login y validación de registro.
     */
    Optional<Usuario> findByEmail(String email);
}
