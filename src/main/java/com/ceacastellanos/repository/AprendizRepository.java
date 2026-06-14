package com.ceacastellanos.repository;

import com.ceacastellanos.model.Aprendiz;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

/**
 * Repositorio para la gestión de datos de la entidad Aprendiz.
 * Hereda las operaciones CRUD proporcionadas por JpaRepository.
 */
@Repository
public interface AprendizRepository extends JpaRepository<Aprendiz, Long> {

}