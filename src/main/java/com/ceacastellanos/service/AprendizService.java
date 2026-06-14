package com.ceacastellanos.service;

import com.ceacastellanos.model.Aprendiz;
import com.ceacastellanos.repository.AprendizRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

/**
 * Servicio encargado de la lógica de negocio
 * relacionada con los aprendices.
 */
@Service
public class AprendizService {

    /**
     * Inyección del repositorio de aprendices.
     */
    @Autowired
    private AprendizRepository repository;

    /**
     * Obtiene todos los aprendices registrados.
     * @return Lista de aprendices.
     */
    public List<Aprendiz> listarTodos() {
        return repository.findAll();
    }

    /**
     * Guarda un nuevo aprendiz en la base de datos.
     * @param aprendiz Datos del aprendiz.
     * @return Aprendiz registrado.
     */
    public Aprendiz guardar(Aprendiz aprendiz) {
        return repository.save(aprendiz);
    }

    /**
     * Busca un aprendiz por su identificador.
     * @param id Identificador del aprendiz.
     * @return Aprendiz encontrado o null si no existe.
     */
    public Aprendiz buscarPorId(Long id) {
        return repository.findById(id).orElse(null);
    }

    /**
     * Elimina un aprendiz por su identificador.
     * @param id Identificador del aprendiz.
     */
    public void eliminar(Long id) {
        repository.deleteById(id);
    }
}