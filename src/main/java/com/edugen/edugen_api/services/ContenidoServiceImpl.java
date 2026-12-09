package com.edugen.edugen_api.services;

import java.util.Optional;

import org.springframework.stereotype.Service;
import com.edugen.edugen_api.models.Contenido;
import com.edugen.edugen_api.repositories.ContenidoRepositoryImpl;

@Service
public class ContenidoServiceImpl implements ContenidoService{

    private final ContenidoRepositoryImpl repositorio;

    public ContenidoServiceImpl(ContenidoRepositoryImpl repositorio) {
        this.repositorio = repositorio;
    }

    @Override
    public Contenido buscarPorTitulo(String titulo) {
        return repositorio.buscarPorTitulo(titulo);
    }

    @Override
    public Optional<Contenido> buscarOptional(String titulo) {
        return Optional.ofNullable(repositorio.buscarPorTitulo(titulo));
    }

    @Override
    public Contenido guardar(Contenido contenido) {
        return repositorio.guardarContenido(contenido);
    }

}
