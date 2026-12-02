package com.edugen.edugen_api.controllers;

import java.util.HashMap;
import java.util.Map;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;


@RestController
@RequestMapping("/api/info") 
public class InfoController {

    @Value("${app.nombre}")
    private String nombre;

    @Value("${app.version}")
    private String version;

    @Value("${app.max-contenidos}")
    private int maxContenidos;

    @Value("${app.autor:desconocido}")
    private String autor;

    @GetMapping("")
    public Map<String, Object> mostrarInfo(){
        Map<String, Object> respuesta = new HashMap<>();
        respuesta.put("nombre", nombre);
        respuesta.put("version", version);
        respuesta.put("maxContenidos", maxContenidos);
        respuesta.put("autor", autor);

        return respuesta;
    }

    
}
