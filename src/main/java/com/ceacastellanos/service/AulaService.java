package com.ceacastellanos.service;

import com.ceacastellanos.model.Aula;
import com.ceacastellanos.repository.AulaRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class AulaService {

    @Autowired
    private AulaRepository repository;

    // Listar todas las aulas
    public List<Aula> listarTodas() {
        return repository.findAll();
    }

    // Guardar aula
    public Aula guardar(Aula aula) {
        return repository.save(aula);
    }
}