package com.ceacastellanos.service;

import com.ceacastellanos.model.Instructor;
import com.ceacastellanos.repository.InstructorRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class InstructorService {

    @Autowired
    private InstructorRepository repository;

    // Listar todos los instructores
    public List<Instructor> listarTodos() {
        return repository.findAll();
    }

    // Guardar instructor
    public Instructor guardar(Instructor instructor) {
        return repository.save(instructor);
    }
}