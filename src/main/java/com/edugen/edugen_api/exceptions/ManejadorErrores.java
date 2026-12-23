package com.edugen.edugen_api.exceptions;

import java.time.LocalDateTime;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.FieldError;
import org.springframework.web.bind.MethodArgumentNotValidException;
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
    public ResponseEntity<Map<String, Object>> usuarioNoEncontrado(UsuarioNoEncontradoException ex) {
        Map<String, Object> cuerpo = new HashMap<>();
        cuerpo.put("mensaje", ex.getMessage());
        cuerpo.put("hora", LocalDateTime.now());

        return ResponseEntity.status(HttpStatus.NOT_FOUND).body(cuerpo);

    }

    @ExceptionHandler(MethodArgumentNotValidException.class)
    public ResponseEntity<Map<String, Object>> manejarValidacion(MethodArgumentNotValidException ex) {
        List<FieldError> lista = ex.getBindingResult().getFieldErrors();
        Map<String, Object> errores = new HashMap<>();
        for (FieldError error : lista){
            errores.put(error.getField(), error.getDefaultMessage());

        } 
        Map<String, Object> cuerpo = new HashMap<>();
        cuerpo.put("mensaje", "Datos de entrada no válidos");
        cuerpo.put("hora", LocalDateTime.now());
        cuerpo.put("errores", errores);
        

        return ResponseEntity.badRequest().body(cuerpo);

    }
}
