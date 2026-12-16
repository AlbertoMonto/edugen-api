package com.edugen.edugen_api.services;

import java.util.List;
import java.util.Optional;

import com.edugen.edugen_api.models.Contenido;

public interface ContenidoService {

    Contenido buscarPorTitulo(String titulo);

    Optional<Contenido> buscarOptional(String titulo);

    Contenido guardar(Contenido contenido);

    Contenido actualizar(Long id, Contenido datos);

    List<Contenido> listar();

    void eliminar(Long id);

}
