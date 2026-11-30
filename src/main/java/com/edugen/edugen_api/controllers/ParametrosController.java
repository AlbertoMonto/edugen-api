package com.edugen.edugen_api.controllers;

import java.util.ArrayList;
import java.util.List;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.edugen.edugen_api.datos.DatosPrueba;
import com.edugen.edugen_api.models.Contenido;

@RestController 
@RequestMapping("/api/parametros")
public class ParametrosController {

    @GetMapping("/filtrados")
    public List<Contenido> filtrar(@RequestParam(required = false) String nivel,
            @RequestParam(required = false) String tipo) {
        List<Contenido> filtrados = new ArrayList<>();

        for (Contenido c : DatosPrueba.contenidos()) {
            boolean pasaNivel = (nivel == null) || c.getNivel().equalsIgnoreCase(nivel);
            boolean pasaTipo = (tipo == null) || c.getTipo().equalsIgnoreCase(tipo);

            if (pasaNivel && pasaTipo) {
                filtrados.add(c);
            }
        }
        return filtrados;
    }

    @GetMapping("/saludo")
    public String saludo(@RequestParam(defaultValue = "visitante") String nombre) {
        return "Hola, " + nombre;
    }

    


}
