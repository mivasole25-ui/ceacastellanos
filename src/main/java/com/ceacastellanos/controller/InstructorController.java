package com.ceacastellanos.controller;

import com.ceacastellanos.model.Instructor;
import com.ceacastellanos.service.InstructorService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

/**
 * Controlador REST para la gestión de instructores.
 * Permite consultar y registrar instructores del CEA Castellanos.
 */
@RestController
@RequestMapping("/instructores")
public class InstructorController {

    /**
     * Inyección del servicio de instructores.
     */
    @Autowired
    private InstructorService service;

    /**
     * Obtiene la lista completa de instructores registrados.
     * @return Lista de instructores.
     */
    @GetMapping
    public List<Instructor> listar() {
        return service.listarTodos();
    }

    /**
     * Registra un nuevo instructor en la base de datos.
     * @param instructor Datos del instructor.
     * @return Instructor registrado.
     */
    @PostMapping
    public Instructor guardar(@RequestBody Instructor instructor) {
        return service.guardar(instructor);
    }
}