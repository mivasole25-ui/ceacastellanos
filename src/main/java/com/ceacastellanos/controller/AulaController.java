package com.ceacastellanos.controller;

import com.ceacastellanos.model.Aula;
import com.ceacastellanos.service.AulaService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/aulas")
public class AulaController {

    @Autowired
    private AulaService service;

    // Listar aulas
    @GetMapping
    public List<Aula> listar() {
        return service.listarTodas();
    }

    // Guardar aula
    @PostMapping
    public Aula guardar(@RequestBody Aula aula) {
        return service.guardar(aula);
    }
}
