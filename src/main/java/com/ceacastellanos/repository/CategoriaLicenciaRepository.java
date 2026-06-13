package com.ceacastellanos.repository;

import com.ceacastellanos.model.CategoriaLicencia;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface CategoriaLicenciaRepository extends JpaRepository<CategoriaLicencia, Long> {

}