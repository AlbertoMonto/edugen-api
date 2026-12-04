package com.edugen.edugen_api.repositories;

import java.util.ArrayList;
import java.util.List;

import org.springframework.stereotype.Repository;

import com.edugen.edugen_api.datos.DatosPrueba;
import com.edugen.edugen_api.models.Contenido;

@Repository
public class ContenidoRepository {

    private final List<Contenido> contenidos = new ArrayList<>(DatosPrueba.contenidos());

    public List<Contenido> listarContenidos() {
        return contenidos;
    }

    public Contenido buscarPorTitulo(String titulo){
            
            for (Contenido c: contenidos){
                if(c.getTitulo().equalsIgnoreCase(titulo)){
                    return c;
                }
            }
            return null;
        }

    public Contenido guardarContenido(Contenido contenido) {
        contenidos.add(contenido);
        return contenido;
    }
}
