package com.edugen.edugen_api.controllers;

import java.util.List;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.edugen.edugen_api.exceptions.ContenidoNoEncontradoException;
import com.edugen.edugen_api.models.Contenido;
import com.edugen.edugen_api.services.ContenidoService;

@RestController
@RequestMapping("/api/busqueda")
public class BusquedaController {

    private final ContenidoService servicio;

    public BusquedaController(ContenidoService servicio) {
        this.servicio = servicio;
    }

    @GetMapping("/{titulo}")
    public Contenido buscar(@PathVariable String titulo) {
        Contenido encontrado = servicio.buscarPorTitulo(titulo);
        if (encontrado == null) {
            throw new ContenidoNoEncontradoException(titulo);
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

    @GetMapping
    public List<Contenido> listarContenidos() {
        return servicio.listar();
    }

    @DeleteMapping("/{id}")
    public void eliminar(@PathVariable Long id) {
        servicio.eliminar(id);
    }

    @PutMapping("/{id}")
    public Contenido actualizar(@PathVariable Long id, @RequestBody Contenido datos) {
        return servicio.actualizar(id, datos);
    }

}
