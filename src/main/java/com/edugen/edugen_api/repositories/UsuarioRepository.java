package com.edugen.edugen_api.repositories;
import java.util.Optional;
import org.springframework.data.jpa.repository.JpaRepository;
import com.edugen.edugen_api.models.Usuario;

public interface UsuarioRepository extends JpaRepository<Usuario, Long> {

    Optional<Usuario> findByEmailIgnoreCase(String email);
    
    boolean existsByEmailIgnoreCase(String email);
}
