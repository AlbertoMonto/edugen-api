package com.edugen.edugen_api.services;

import java.util.List;
import java.util.Optional;

import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import com.edugen.edugen_api.exceptions.EmailYaRegistradoException;
import com.edugen.edugen_api.exceptions.UsuarioNoEncontradoException;
import com.edugen.edugen_api.models.Usuario;
import com.edugen.edugen_api.repositories.UsuarioRepository;
import com.edugen.edugen_api.utils.FormateadorTitulos;

@Service
public class UsuarioServiceImpl implements UsuarioService {

    private final UsuarioRepository repositorio;
    private final FormateadorTitulos formateador;
    private final PasswordEncoder passwordEncoder;

    public UsuarioServiceImpl(UsuarioRepository repositorio, FormateadorTitulos formateador,
            PasswordEncoder passwordEncoder) {
        this.repositorio = repositorio;
        this.formateador = formateador;
        this.passwordEncoder = passwordEncoder;
    }

    @Override
    public List<Usuario> listar() {
        return repositorio.findAll();
    }

    @Override
    public Optional<Usuario> buscarPorEmail(String email) {
        return repositorio.findByEmailIgnoreCase(email);
    }

    @Override
    public Usuario guardar(Usuario usuario) {
        if (repositorio.existsByEmailIgnoreCase(usuario.getEmail())) {
            throw new EmailYaRegistradoException(usuario.getEmail());
        }

        String texto = usuario.getNombre();
        String password = passwordEncoder.encode(usuario.getPassword());
        usuario.setPassword(password);
        usuario.setNombre(formateador.formatear(texto));
        usuario.setRol("USER");

        return repositorio.save(usuario);
    }

    @Override
    public Usuario buscarPorId(Long id) {
        return repositorio.findById(id).orElseThrow(() -> new UsuarioNoEncontradoException(id));
    }

}
