package com.edugen.edugen_api.controllers;

import java.util.ArrayList;
import java.util.List;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import com.edugen.edugen_api.models.Contenido;
import com.edugen.edugen_api.datos.DatosPrueba;
import com.edugen.edugen_api.dto.ContenidoDTO;





@RestController 
@RequestMapping("/api/contenidos")
public class ContenidoController {

    @GetMapping("")
    public List<Contenido> devolverLista(){
        List<Contenido> respuesta = new ArrayList<>();
        respuesta.addAll(DatosPrueba.contenidos());
        return respuesta;
    }

    @GetMapping("/destacado")
    public Contenido devolverDestacado(){
        Contenido destacado = DatosPrueba.contenidos().get(1);
        return destacado;
    }

    @GetMapping("/DTO")
    public List<ContenidoDTO> devolverDTO(){
        List<Contenido> contenidos = DatosPrueba.contenidos();
        ContenidoDTO contenido1 = new ContenidoDTO(contenidos.get(0).getTitulo(), contenidos.get(0).getNivel());
        ContenidoDTO contenido2 = new ContenidoDTO(contenidos.get(1).getTitulo(), contenidos.get(1).getNivel());
        List<ContenidoDTO> respuesta = new ArrayList<>();
        respuesta.add(contenido1);
        respuesta.add(contenido2);
        return respuesta;
    }
    
    @GetMapping("/{id}")
    public Contenido buscar(@PathVariable long id) {
        for (Contenido c : DatosPrueba.contenidos()) {
            if (c.getId() == id) {
                return c;
            }
        }
        return null;
    }

    @PostMapping
    public Contenido crear(@RequestBody Contenido contenido) {
        return contenido;
}

}