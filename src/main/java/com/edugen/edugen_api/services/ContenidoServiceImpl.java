package com.edugen.edugen_api.services;

import java.util.Optional;

import org.springframework.stereotype.Service;
import com.edugen.edugen_api.models.Contenido;
import com.edugen.edugen_api.repositories.ContenidoRepository;
import com.edugen.edugen_api.utils.FormateadorTitulos;

@Service
public class ContenidoServiceImpl implements ContenidoService{

    private final ContenidoRepository repositorio;
    private final FormateadorTitulos formateador;

    public ContenidoServiceImpl(ContenidoRepository repositorio, FormateadorTitulos formateador) {
        this.repositorio = repositorio;
        this.formateador = formateador;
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
        String texto = contenido.getTitulo();
        contenido.setTitulo(formateador.formatear(texto));
        return repositorio.guardarContenido(contenido);
    }

}
