package com.edugen.edugen_api.services;

import java.util.List;
import java.util.Optional;

import org.springframework.stereotype.Service;

import com.edugen.edugen_api.exceptions.ContenidoNoEncontradoException;
import com.edugen.edugen_api.models.Contenido;
import com.edugen.edugen_api.repositories.ContenidoRepository;
import com.edugen.edugen_api.utils.FormateadorTitulos;

@Service
public class ContenidoServiceImpl implements ContenidoService {

    private final ContenidoRepository repositorio;
    private final FormateadorTitulos formateador;

    public ContenidoServiceImpl(ContenidoRepository repositorio, FormateadorTitulos formateador) {
        this.repositorio = repositorio;
        this.formateador = formateador;
    }

    @Override
    public Contenido buscarPorTitulo(String titulo) {
        return repositorio.findByTituloIgnoreCase(titulo).orElse(null);
    }

    @Override
    public Optional<Contenido> buscarOptional(String titulo) {
        return repositorio.findByTituloIgnoreCase(titulo);
    }

    @Override
    public Contenido guardar(Contenido contenido) {
        String texto = contenido.getTitulo();
        contenido.setTitulo(formateador.formatear(texto));
        return repositorio.save(contenido);
    }

    @Override
    public List<Contenido> listar() {
        return repositorio.findAll();
    }

    @Override
    public void eliminar(Long id) {
        repositorio.deleteById(id);
    }

    @Override
    public Contenido actualizar(Long id, Contenido datos) {
        Contenido existente = repositorio.findById(id)
                .orElseThrow(() -> new ContenidoNoEncontradoException(String.valueOf(id)));

        existente.setTitulo(formateador.formatear(datos.getTitulo()));
        existente.setTipo(datos.getTipo());
        existente.setNivel(datos.getNivel());

        return repositorio.save(existente);
    }

}
