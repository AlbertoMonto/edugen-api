package com.edugen.edugen_api.controllers;

import java.util.ArrayList;
import java.util.List;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;

import com.edugen.edugen_api.datos.DatosPrueba;
import com.edugen.edugen_api.dto.UsuarioDTO;
import com.edugen.edugen_api.models.Usuario;

@Controller
public class UsuarioVistaController {

    @GetMapping("/usuario")
    public String mostrarUsuario(Model model) {
        Usuario u = DatosPrueba.usuarios().get(2);
        UsuarioDTO dto = new UsuarioDTO(u);

        model.addAttribute("Titulo", "Ficha de usuario");
        model.addAttribute("resultado", dto);
        return "infoUsuario";
    }

    // Esta página pone su PROPIA lista, que tapa la del @ModelAttribute
    @GetMapping("/usuarios1")
    public String listarUsuarios(Model model) {
        List<UsuarioDTO> lista = new ArrayList<>();
        List<Usuario> usuarios = DatosPrueba.usuarios();
        Usuario u1 = usuarios.get(0);
        Usuario u2 = usuarios.get(1);
        Usuario u3 = usuarios.get(2);

        lista.add(new UsuarioDTO(u1));
        lista.add(new UsuarioDTO(u2));
        lista.add(new UsuarioDTO(u3));

        model.addAttribute("Titulo", "Lista de usuarios");
        model.addAttribute("usuarios", lista);
        return "listaUsuarios";
    }

    // Esta página NO pone ninguna lista: la recibe del @ModelAttribute
    @GetMapping("/usuarios2")
    public String listarUsuarios2(Model model) {
        model.addAttribute("Titulo", "Lista de usuarios (desde @ModelAttribute)");
        return "listaUsuarios";
    }

    @ModelAttribute("usuarios")
    public List<UsuarioDTO> cargarUsuarios() {
        List<UsuarioDTO> lista = new ArrayList<>();
        List<Usuario> usuarios = DatosPrueba.usuarios();
        lista.add(new UsuarioDTO(usuarios.get(0)));
        lista.add(new UsuarioDTO(usuarios.get(1)));
        lista.add(new UsuarioDTO(usuarios.get(2)));
        return lista;
    }
}