package com.ProyectoFinalModulo3Parte2.Motos.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.ProyectoFinalModulo3Parte2.Motos.model.moto;

import java.util.List;

public interface MotoRepository extends JpaRepository<moto, Long> {
    // findAll() ejecuta SELECT * de la tabla moto
    List<moto> findByMarcaContainingIgnoreCaseOrModeloContainingIgnoreCase(String marca, String modelo);
}
