package com.com.example.AppSemana2Backend.model;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;

/**
 * Entidad JPA que coincide con la data class Registro del proyecto Android.
 */
@Entity
public class Registro {

    // Clave Primaria
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String evento;
    private String nombre;
    private String correo;

    // Coincide con Int en Kotlin
    private Integer entradas;

    // Coincide con Long en Kotlin (timestamp)
    private Long fechaRegistro;

    // NUEVOS CAMPOS PARA HACER COMPATIBLE CON ANDROID
    private String fechaEvento;    // String en Android
    private Boolean esRemoto;      // Boolean en Android

    // ------------------------------------------
    // Constructor Vacío (Requerido por JPA/Hibernate)
    // ------------------------------------------
    public Registro() {}

    // ------------------------------------------
    // Getters y Setters
    // ------------------------------------------

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getEvento() {
        return evento;
    }

    public void setEvento(String evento) {
        this.evento = evento;
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public String getCorreo() {
        return correo;
    }

    public void setCorreo(String correo) {
        this.correo = correo;
    }

    public Integer getEntradas() {
        return entradas;
    }

    public void setEntradas(Integer entradas) {
        this.entradas = entradas;
    }

    public Long getFechaRegistro() {
        return fechaRegistro;
    }

    public void setFechaRegistro(Long fechaRegistro) {
        this.fechaRegistro = fechaRegistro;
    }

    public String getFechaEvento() {
        return fechaEvento;
    }

    public void setFechaEvento(String fechaEvento) {
        this.fechaEvento = fechaEvento;
    }

    public Boolean getEsRemoto() {
        return esRemoto;
    }

    public void setEsRemoto(Boolean esRemoto) {
        this.esRemoto = esRemoto;
    }
}
