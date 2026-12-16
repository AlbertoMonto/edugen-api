package com.edugen.edugen_api.exceptions;

import java.time.LocalDateTime;
import java.util.HashMap;
import java.util.Map;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

@RestControllerAdvice
public class ManejadorErrores {

    @ExceptionHandler(ContenidoNoEncontradoException.class)
    public ResponseEntity<Map<String, Object>> contenidoNoEncontrado(ContenidoNoEncontradoException ex) {
        Map<String, Object> cuerpo = new HashMap<>();
        cuerpo.put("mensaje", ex.getMessage());
        cuerpo.put("hora", LocalDateTime.now());

        return ResponseEntity.status(HttpStatus.NOT_FOUND).body(cuerpo);

    }

    @ExceptionHandler(UsuarioNoEncontradoException.class)
    public ResponseEntity<Map<String, Object>> UsuarioNoEncontrado(UsuarioNoEncontradoException ex) {
        Map<String, Object> cuerpo = new HashMap<>();
        cuerpo.put("mensaje", ex.getMessage());
        cuerpo.put("hora", LocalDateTime.now());

        return ResponseEntity.status(HttpStatus.NOT_FOUND).body(cuerpo);

    }
}
