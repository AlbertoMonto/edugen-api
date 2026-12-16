package com.edugen.edugen_api.datos;

import java.util.ArrayList;
import java.util.List;

import com.edugen.edugen_api.models.Contenido;
import com.edugen.edugen_api.models.Usuario;

public class DatosPrueba {

    public static List<Contenido> contenidos() {
        List<Contenido> lista = new ArrayList<>();
        lista.add(new Contenido(1L, "Introducción a Python", "resumen", "secundaria"));
        lista.add(new Contenido(2L, "Fracciones para primaria", "test", "primaria"));
        lista.add(new Contenido(3L, "La célula", "explicación", "secundaria"));
        lista.add(new Contenido(4L, "Sumas y restas", "test", "primaria"));
        return lista;
    }

    public static List<Usuario> usuarios() {
        List<Usuario> lista = new ArrayList<>();
        lista.add(new Usuario(1L, "pedro", "pedro@edugen.com", "alumno", "aaa"));
        lista.add(new Usuario(2L, "juan", "juan@edugen.com", "profesor", "bbb"));
        lista.add(new Usuario(3L, "alonso", null, "alumno", "ccc"));
        return lista;
    }
}