package com.ceacastellanos.model;

import jakarta.persistence.*;

/**
 * Entidad que representa un aprendiz del CEA Castellanos.
 * Almacena la información personal de los estudiantes registrados.
 */
@Entity
@Table(name = "aprendices")
public class Aprendiz {

    /**
     * Identificador único del aprendiz.
     */
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    /**
     * Nombre completo del aprendiz.
     */
    private String nombre;

    /**
     * Número de documento de identidad.
     */
    private String documento;

    /**
     * Correo electrónico del aprendiz.
     */
    private String correo;

    /**
     * Número de teléfono de contacto.
     */
    private String telefono;

    public Aprendiz() {
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public String getDocumento() {
        return documento;
    }

    public void setDocumento(String documento) {
        this.documento = documento;
    }

    public String getCorreo() {
        return correo;
    }

    public void setCorreo(String correo) {
        this.correo = correo;
    }

    public String getTelefono() {
        return telefono;
    }

    public void setTelefono(String telefono) {
        this.telefono = telefono;
    }
}