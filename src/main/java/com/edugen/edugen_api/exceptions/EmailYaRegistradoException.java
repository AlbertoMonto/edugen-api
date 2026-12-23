package com.edugen.edugen_api.exceptions;

public class EmailYaRegistradoException extends RuntimeException{

    private final String email;

    public EmailYaRegistradoException(String email) {
        super("Ya existe una cuenta con el email " + email);
        this.email = email;
    }

    public String getEmail() {
        return email;
    }
}
