package com.edugen.edugen_api.exceptions;

public class UsuarioNoEncontradoException extends RuntimeException {

    private final Long id;

    public UsuarioNoEncontradoException(Long id) {
        super("No existe el usuario " + id);
        this.id = id;
    }

    public Long getId() {
        return id;
    }
}

