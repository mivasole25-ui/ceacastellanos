package com.ceacastellanos.service;

import com.ceacastellanos.model.Aprendiz;
import com.ceacastellanos.repository.AprendizRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class AprendizService {

    @Autowired
    private AprendizRepository repository;

    public List<Aprendiz> listarTodos() {
        return repository.findAll();
    }

    public Aprendiz guardar(Aprendiz aprendiz) {
        return repository.save(aprendiz);
    }

    public Aprendiz buscarPorId(Long id) {
        return repository.findById(id).orElse(null);
    }

    public void eliminar(Long id) {
        repository.deleteById(id);
    }
}