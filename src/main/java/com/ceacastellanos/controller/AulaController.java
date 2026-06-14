package com.ceacastellanos.controller;

import com.ceacastellanos.model.Aula;
import com.ceacastellanos.service.AulaService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

/**
 * Controlador REST para la gestión de aulas.
 * Permite consultar y registrar aulas del CEA Castellanos.
 */
@RestController
@RequestMapping("/aulas")
public class AulaController {

    /**
     * Inyección del servicio de aulas.
     */
    @Autowired
    private AulaService service;

    /**
     * Obtiene la lista completa de aulas registradas.
     * @return Lista de aulas.
     */
    @GetMapping
    public List<Aula> listar() {
        return service.listarTodas();
    }

    /**
     * Registra una nueva aula en la base de datos.
     * @param aula Datos del aula.
     * @return Aula registrada.
     */
    @PostMapping
    public Aula guardar(@RequestBody Aula aula) {
        return service.guardar(aula);
    }
}