package com.edugen.edugen_api.controllers;

import java.util.ArrayList;
import java.util.List;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.edugen.edugen_api.dto.RegistroUsuarioDTO;
import com.edugen.edugen_api.dto.UsuarioDTO;
import com.edugen.edugen_api.models.Usuario;
import com.edugen.edugen_api.services.UsuarioService;

import jakarta.validation.Valid;

@RestController
@RequestMapping("/api/usuarios")
public class UsuarioController {

    private final UsuarioService servicio;

    public UsuarioController( UsuarioService servicio){
        this.servicio = servicio;
    }

    @GetMapping
    public List<UsuarioDTO> devolverLista() {
        List<UsuarioDTO> respuesta = new ArrayList<>();
        for (Usuario u : servicio.listar()) {
            respuesta.add(new UsuarioDTO(u));
        }
        return respuesta;
    }

    @GetMapping("/{id}")
    public UsuarioDTO buscar(@PathVariable Long id) {
        Usuario u = servicio.buscarPorId(id);
        UsuarioDTO uDto = new UsuarioDTO(u);
        return uDto;
        
        
    }

    @PostMapping
    public UsuarioDTO crear(@Valid @RequestBody RegistroUsuarioDTO datos) {
        Usuario usuario = new Usuario();
        usuario.setEmail(datos.getEmail());
        usuario.setNombre(datos.getNombre());
        usuario.setPassword(datos.getPassword());
        UsuarioDTO usuarioDTO = new UsuarioDTO(servicio.guardar(usuario));
        return usuarioDTO;
    }
}