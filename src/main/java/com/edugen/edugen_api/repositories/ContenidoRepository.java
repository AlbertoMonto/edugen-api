package com.edugen.edugen_api.repositories;

import java.util.List;

import com.edugen.edugen_api.models.Contenido;

public interface ContenidoRepository {

    List<Contenido> listarContenidos();
    
    Contenido buscarPorTitulo(String titulo);

    Contenido guardarContenido(Contenido contenido);
}
