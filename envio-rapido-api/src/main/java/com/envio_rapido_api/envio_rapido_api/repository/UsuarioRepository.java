package com.envio_rapido_api.envio_rapido_api.repository;

import com.envio_rapido_api.envio_rapido_api.model.Usuario;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
public interface UsuarioRepository extends JpaRepository<Usuario, Long> {
    Optional<Usuario> encontrarPorNomeDeUsuario(String nomeUsuario);

}
