package com.edugen.edugen_api.repositories;

import java.util.ArrayList;
import java.util.List;

import org.springframework.stereotype.Repository;

import com.edugen.edugen_api.datos.DatosPrueba;
import com.edugen.edugen_api.models.Contenido;

@Repository
public class ContenidoRepositoryImpl implements ContenidoRepository {

    private final List<Contenido> contenidos = new ArrayList<>(DatosPrueba.contenidos());

    @Override
    public List<Contenido> listarContenidos() {
        return contenidos;
    }

    @Override
    public Contenido buscarPorTitulo(String titulo) {

        for (Contenido c : contenidos) {
            if (c.getTitulo().equalsIgnoreCase(titulo)) {
                return c;
            }
        }
        return null;
    }

    @Override
    public Contenido guardarContenido(Contenido contenido) {
        contenidos.add(contenido);
        return contenido;
    }
}
