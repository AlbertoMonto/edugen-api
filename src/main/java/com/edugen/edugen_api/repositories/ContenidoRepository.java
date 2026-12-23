package com.edugen.edugen_api.repositories;

import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;

import com.edugen.edugen_api.models.Contenido;

public interface ContenidoRepository extends JpaRepository<Contenido, Long> {

    Optional<Contenido> findByTituloIgnoreCase(String titulo);

    
}
