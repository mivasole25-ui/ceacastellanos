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

    @GetMapping("/{id}")
    public Aprendiz buscarPorId(@PathVariable Long id) {
        return service.buscarPorId(id);
    }

    @PostMapping
    public Aprendiz guardar(@RequestBody Aprendiz aprendiz) {
        return service.guardar(aprendiz);
    }

    @PutMapping("/{id}")
    public Aprendiz actualizar(@PathVariable Long id, @RequestBody Aprendiz aprendiz) {
        aprendiz.setId(id);
        return service.guardar(aprendiz);
    }

    @DeleteMapping("/{id}")
    public void eliminar(@PathVariable Long id) {
        service.eliminar(id);
    }
}