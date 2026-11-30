package com.edugen.edugen_api.datos;

import java.util.ArrayList;
import java.util.List;

import com.edugen.edugen_api.models.Contenido;

public class DatosPrueba {

    public static List<Contenido> contenidos() {
        List<Contenido> lista = new ArrayList<>();
        lista.add(new Contenido(1, "Introducción a Python", "resumen", "secundaria"));
        lista.add(new Contenido(2, "Fracciones para primaria", "test", "primaria"));
        lista.add(new Contenido(3, "La célula", "explicación", "secundaria"));
        lista.add(new Contenido(4, "Sumas y restas", "test", "primaria"));
        return lista;
    }
}