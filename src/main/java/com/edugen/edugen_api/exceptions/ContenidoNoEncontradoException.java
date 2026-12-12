package com.edugen.edugen_api.exceptions;

public class ContenidoNoEncontradoException extends RuntimeException {

    private final String titulo;

    public ContenidoNoEncontradoException(String titulo) {
        super("No existe el contenido " + titulo);
        this.titulo = titulo;
    }

    public String getTitulo() {
        return titulo;
    }
}
