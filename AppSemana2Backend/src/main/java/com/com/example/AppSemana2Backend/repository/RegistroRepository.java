package com.com.example.AppSemana2Backend.repository; // ⬅️ Paquete Repository

import com.com.example.AppSemana2Backend.model.Registro;
import org.springframework.data.jpa.repository.JpaRepository;

/**
 * Interfaz de Repositorio para la entidad Registro.
 * * Extender JpaRepository proporciona todos los métodos CRUD básicos.
 * Los parámetros son:
 * 1. Registro: La entidad con la que trabajará el repositorio.
 * 2. Long: El tipo de dato de la clave primaria (Long para el ID de Registro).
 */
public interface RegistroRepository extends JpaRepository<Registro, Long> {

    // Spring Data JPA inyecta automáticamente la implementación de todos los métodos CRUD aquí.
    // No se necesita escribir más código.
}