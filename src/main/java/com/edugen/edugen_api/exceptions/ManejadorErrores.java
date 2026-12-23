package com.edugen.edugen_api.exceptions;

import java.time.LocalDateTime;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import org.springframework.dao.DataIntegrityViolationException;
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

        return ResponseEntity.status(HttpStatus.NOT_FOUND).body(crearCuerpo(ex.getMessage()));

    }

    @ExceptionHandler(UsuarioNoEncontradoException.class)
    public ResponseEntity<Map<String, Object>> usuarioNoEncontrado(UsuarioNoEncontradoException ex) {

        return ResponseEntity.status(HttpStatus.NOT_FOUND).body(crearCuerpo(ex.getMessage()));

    }

    @ExceptionHandler(MethodArgumentNotValidException.class)
    public ResponseEntity<Map<String, Object>> manejarValidacion(MethodArgumentNotValidException ex) {
        List<FieldError> lista = ex.getBindingResult().getFieldErrors();
        Map<String, Object> errores = new HashMap<>();
        for (FieldError error : lista) {
            errores.put(error.getField(), error.getDefaultMessage());

        }
        Map<String, Object> cuerpo = crearCuerpo("Datos de entrada no válidos");
        cuerpo.put("errores", errores);

        return ResponseEntity.badRequest().body(cuerpo);

    }

    @ExceptionHandler(EmailYaRegistradoException.class)
    public ResponseEntity<Map<String, Object>> emailYaRegistrado(EmailYaRegistradoException ex) {
        return ResponseEntity.status(HttpStatus.CONFLICT).body(crearCuerpo(ex.getMessage()));

    }

    @ExceptionHandler(DataIntegrityViolationException.class)
    public ResponseEntity<Map<String, Object>> conflictoDeDatos(DataIntegrityViolationException ex) {
        return ResponseEntity.status(HttpStatus.CONFLICT).body(crearCuerpo("Los datos entran en conflicto con información ya existente"));

    }

    private Map<String, Object> crearCuerpo(String mensaje) {
        Map<String, Object> cuerpo = new HashMap<>();
        cuerpo.put("mensaje", mensaje);
        cuerpo.put("hora", LocalDateTime.now());
        return cuerpo;
    }
}
