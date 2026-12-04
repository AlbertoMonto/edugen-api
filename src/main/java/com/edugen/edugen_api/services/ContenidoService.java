package com.edugen.edugen_api.services;

import org.springframework.stereotype.Service;
import com.edugen.edugen_api.models.Contenido;
import com.edugen.edugen_api.repositories.ContenidoRepository;

@Service 
public class ContenidoService {

    private final ContenidoRepository repositorio;

    public ContenidoService(ContenidoRepository repositorio) {
        this.repositorio = repositorio;
    }

        public Contenido buscarPorTitulo(String titulo){
            return repositorio.buscarPorTitulo(titulo);
        }

        public Contenido guardar(Contenido contenido) {
        return repositorio.guardarContenido(contenido);
    }
}
