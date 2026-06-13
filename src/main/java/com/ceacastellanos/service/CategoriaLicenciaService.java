package com.ceacastellanos.service;

import com.ceacastellanos.model.CategoriaLicencia;
import com.ceacastellanos.repository.CategoriaLicenciaRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class CategoriaLicenciaService {

    @Autowired
    private CategoriaLicenciaRepository repository;

    // Listar todas las categorías
    public List<CategoriaLicencia> listarTodas() {
        return repository.findAll();
    }

    // Guardar una categoría
    public CategoriaLicencia guardar(CategoriaLicencia categoria) {
        return repository.save(categoria);
    }
}