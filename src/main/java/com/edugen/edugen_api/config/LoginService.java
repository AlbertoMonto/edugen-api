package com.edugen.edugen_api.config;

import org.springframework.security.core.userdetails.User;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.stereotype.Service;

import com.edugen.edugen_api.models.Usuario;
import com.edugen.edugen_api.repositories.UsuarioRepository;

@Service
public class LoginService implements UserDetailsService {

    private final UsuarioRepository repositorio;

    public LoginService(UsuarioRepository repositorio) {
        this.repositorio = repositorio;
    }

    @Override
    public UserDetails loadUserByUsername(String username) throws UsernameNotFoundException {
        Usuario u = repositorio.findByEmailIgnoreCase(username).orElseThrow(() -> new UsernameNotFoundException(username));
        return User.withUsername(u.getEmail())
                .password(u.getPassword())
                .roles(u.getRol())
                .build();

    }

}
