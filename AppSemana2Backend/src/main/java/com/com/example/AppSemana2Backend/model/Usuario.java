package com.example.appsemana2.model;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;

/**
 * Entidad Usuario
 * Representa a los usuarios del sistema para login, registro y control de roles.
 */
@Entity
@Table(name = "usuarios")
public class Usuario {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String email;
    private String password;

    /**
     * Roles permitidos:
     * ADMIN, CLIENTE, VENDEDOR, INVITADO
     */
    private String rol;

    // 🔹 Constructor vacío obligatorio para JPA
    public Usuario() {
    }

    // 🔹 Constructor con campos
    public Usuario(String email, String password, String rol) {
        this.email = email;
        this.password = password;
        this.rol = rol;
    }

    // 🔹 Getters y Setters
    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public String getPassword() {
        return password;
    }

    /**
     * ⚠️ Para el proyecto académico NO es obligatorio encriptar,
     * pero en un sistema real debería ir hasheada.
     */
    public void setPassword(String password) {
        this.password = password;
    }

    public String getRol() {
        return rol;
    }

    public void setRol(String rol) {
        this.rol = rol;
    }
}
