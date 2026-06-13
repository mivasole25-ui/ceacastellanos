package com.ceacastellanos.controller;

import com.ceacastellanos.model.Instructor;
import com.ceacastellanos.service.InstructorService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/instructores")
public class InstructorController {

    @Autowired
    private InstructorService service;

    // Listar instructores
    @GetMapping
    public List<Instructor> listar() {
        return service.listarTodos();
    }

    // Guardar instructor
    @PostMapping
    public Instructor guardar(@RequestBody Instructor instructor) {
        return service.guardar(instructor);
    }
}