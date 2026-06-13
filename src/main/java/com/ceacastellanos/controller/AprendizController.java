package com.ceacastellanos.controller;

import com.ceacastellanos.model.Aprendiz;
import com.ceacastellanos.service.AprendizService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/aprendices")
public class AprendizController {

    @Autowired
    private AprendizService service;

    @GetMapping
    public List<Aprendiz> listar() {
        return service.listarTodos();
    }

    @PostMapping
    public Aprendiz guardar(@RequestBody Aprendiz aprendiz) {
        return service.guardar(aprendiz);
    }
}