package com.edugen.edugen_api.services;

import java.util.List;

import org.springframework.stereotype.Service;

import com.edugen.edugen_api.datos.DatosPrueba;
import com.edugen.edugen_api.models.Contenido;

@Service 
public class ContenidoService {

        public Contenido buscarPorTitulo(String titulo){
            List<Contenido> lista = DatosPrueba.contenidos();

            for (Contenido c: lista){
                if(c.getTitulo().equalsIgnoreCase(titulo)){
                    return c;
                }
            }
            return null;
        }
}
