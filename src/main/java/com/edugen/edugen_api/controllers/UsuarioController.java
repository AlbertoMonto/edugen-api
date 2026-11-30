package com.edugen.edugen_api.controllers;

import java.util.ArrayList;
import java.util.List;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.edugen.edugen_api.datos.DatosPrueba;
import com.edugen.edugen_api.dto.UsuarioDTO;
import com.edugen.edugen_api.models.Contenido;
import com.edugen.edugen_api.models.Usuario;

@RestController
@RequestMapping("/api/usuarios")
public class UsuarioController {

    @GetMapping
    public List<UsuarioDTO> devolverLista() {
        List<UsuarioDTO> respuesta = new ArrayList<>();
        for (Usuario u : DatosPrueba.usuarios()) {
            respuesta.add(new UsuarioDTO(u));
        }
        return respuesta;
    }

    @GetMapping("/primero")
    public UsuarioDTO devolverPrimero() {
        return new UsuarioDTO(DatosPrueba.usuarios().get(0));
    }

    @GetMapping("/{id}")
    public UsuarioDTO buscar(@PathVariable long id) {
        for (Usuario u : DatosPrueba.usuarios()) {
            UsuarioDTO uDTO = new UsuarioDTO(u);
            if (u.getId() == id) {
                return uDTO;
            }
        }
        return null;
    }

    @PostMapping
    public UsuarioDTO crear(@RequestBody Usuario usuario) {
        UsuarioDTO usuarioDTO= new UsuarioDTO(usuario);
        return usuarioDTO;
    }
}