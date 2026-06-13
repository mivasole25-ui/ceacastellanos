package com.ceacastellanos.controller;

import com.ceacastellanos.model.CategoriaLicencia;
import com.ceacastellanos.service.CategoriaLicenciaService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/categorias")
public class CategoriaLicenciaController {

    @Autowired
    private CategoriaLicenciaService service;

    // Listar categorías
    @GetMapping
    public List<CategoriaLicencia> listar() {
        return service.listarTodas();
    }

    // Guardar categoría
    @PostMapping
    public CategoriaLicencia guardar(@RequestBody CategoriaLicencia categoria) {
        return service.guardar(categoria);
    }
}