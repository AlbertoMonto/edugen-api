package com.edugen.edugen_api.services;

import java.util.List;
import java.util.Optional;
import com.edugen.edugen_api.models.Usuario;

public interface UsuarioService {

    List<Usuario> listar();

    Optional<Usuario> buscarPorEmail(String email);

    Usuario guardar(Usuario usuario);

    Usuario buscarPorId(Long id);
}
