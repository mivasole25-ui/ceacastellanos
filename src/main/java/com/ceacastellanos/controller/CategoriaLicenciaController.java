package com.ceacastellanos.controller;

import com.ceacastellanos.model.CategoriaLicencia;
import com.ceacastellanos.service.CategoriaLicenciaService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

/**
 * Controlador REST para la gestión de categorías de licencia.
 * Permite consultar y registrar categorías de licencia.
 */
@RestController
@RequestMapping("/categorias")
public class CategoriaLicenciaController {

    /**
     * Inyección del servicio de categorías.
     */
    @Autowired
    private CategoriaLicenciaService service;

    /**
     * Obtiene la lista completa de categorías registradas.
     * @return Lista de categorías de licencia.
     */
    @GetMapping
    public List<CategoriaLicencia> listar() {
        return service.listarTodas();
    }

    /**
     * Registra una nueva categoría de licencia.
     * @param categoria Datos de la categoría.
     * @return Categoría registrada.
     */
    @PostMapping
    public CategoriaLicencia guardar(@RequestBody CategoriaLicencia categoria) {
        return service.guardar(categoria);
    }
}