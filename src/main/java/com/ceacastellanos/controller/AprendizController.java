package com.ceacastellanos.controller;

import com.ceacastellanos.model.Aprendiz;
import com.ceacastellanos.service.AprendizService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

/**
 * Controlador REST para la gestión de aprendices.
 * Permite realizar operaciones CRUD mediante peticiones HTTP.
 */
@RestController
@RequestMapping("/aprendices")
public class AprendizController {

    /**
     * Inyección del servicio de aprendices.
     */
    @Autowired
    private AprendizService service;

    /**
     * Obtiene la lista completa de aprendices registrados.
     * @return Lista de aprendices.
     */
    @GetMapping
    public List<Aprendiz> listar() {
        return service.listarTodos();
    }

    /**
     * Busca un aprendiz por su identificador.
     * @param id Identificador del aprendiz.
     * @return Aprendiz encontrado.
     */
    @GetMapping("/{id}")
    public Aprendiz buscarPorId(@PathVariable Long id) {
        return service.buscarPorId(id);
    }

    /**
     * Registra un nuevo aprendiz en la base de datos.
     * @param aprendiz Datos del aprendiz.
     * @return Aprendiz registrado.
     */
    @PostMapping
    public Aprendiz guardar(@RequestBody Aprendiz aprendiz) {
        return service.guardar(aprendiz);
    }

    /**
     * Actualiza la información de un aprendiz existente.
     * @param id Identificador del aprendiz.
     * @param aprendiz Nuevos datos del aprendiz.
     * @return Aprendiz actualizado.
     */
    @PutMapping("/{id}")
    public Aprendiz actualizar(@PathVariable Long id, @RequestBody Aprendiz aprendiz) {
        aprendiz.setId(id);
        return service.guardar(aprendiz);
    }

    /**
     * Elimina un aprendiz de la base de datos.
     * @param id Identificador del aprendiz.
     */
    @DeleteMapping("/{id}")
    public void eliminar(@PathVariable Long id) {
        service.eliminar(id);
    }
}