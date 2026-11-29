package com.edugen.edugen_api.controllers;

import java.util.ArrayList;
import java.util.List;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;

import com.edugen.edugen_api.dto.UsuarioDTO;
import com.edugen.edugen_api.models.Usuario;

@Controller
public class UsuarioVistaController {

    @GetMapping("/usuario")
    public String mostrarUsuario(Model model) {
        Usuario u = new Usuario(1, "pedro", null, "alumno", "aaa");
        UsuarioDTO dto = new UsuarioDTO(u);

        model.addAttribute("Titulo", "Ficha de usuario");
        model.addAttribute("resultado", dto);
        return "infoUsuario";
    }

    @GetMapping("/usuarios")
    public String listarUsuarios(Model model) {
        List<UsuarioDTO> lista = new ArrayList<>();
        Usuario u1 = new Usuario(1, "pedro", "pedro@edugen.com", "alumno", "aaa");
        Usuario u2 = new Usuario(2, "juan", "juan@edugen.com", "profesor", "aaa");
        Usuario u3 = new Usuario(3, "alonso", "alonso@edugen.com", "profesor", "aaa");

        lista.add(new UsuarioDTO(u1));
        lista.add(new UsuarioDTO(u2));
        lista.add(new UsuarioDTO(u3));
        
        model.addAttribute("Titulo", "Lista de usuarios");
        model.addAttribute("usuarios", lista);
        return "listaUsuarios";
}
}