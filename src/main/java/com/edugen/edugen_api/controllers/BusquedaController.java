package com.edugen.edugen_api.controllers;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.server.ResponseStatusException;

import java.util.Optional;
import org.springframework.http.ResponseEntity;

import com.edugen.edugen_api.models.Contenido;
import com.edugen.edugen_api.services.ContenidoServiceImpl;

@RestController
@RequestMapping("/api/busqueda")
public class BusquedaController {

    private final ContenidoServiceImpl servicio;

    public BusquedaController(ContenidoServiceImpl servicio) {
        this.servicio = servicio;
    }

    @GetMapping("/{titulo}")
    public Contenido buscar(@PathVariable String titulo) {
        Contenido encontrado = servicio.buscarPorTitulo(titulo);
        if (encontrado == null) {
            throw new ResponseStatusException(HttpStatus.NOT_FOUND, "No existe el contenido " + titulo);
        }
        return encontrado;
    }

    @GetMapping("/optional/{titulo}")
    public ResponseEntity<Contenido> buscarConOptional(@PathVariable String titulo) {
        return servicio.buscarOptional(titulo)
                .map(ResponseEntity::ok)
                .orElseGet(() -> ResponseEntity.notFound().build());
    }

    @PostMapping
    public Contenido crear(@RequestBody Contenido contenido) {
        return servicio.guardar(contenido);
    }
}
