package com.envio_rapido_api.envio_rapido_api.security;

import com.envio_rapido_api.envio_rapido_api.model.Usuario;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.junit.jupiter.api.Assertions.assertTrue;
import static org.junit.jupiter.api.Assertions.assertEquals;

public class JwtServiceTest {

    private JwtService jwtService;
    private Usuario usuario;

    @BeforeEach
    void setup() {
        jwtService = new JwtService();
        usuario = new Usuario();
        usuario.setNomeUsuario("marcelo");
        usuario.setSenhaUsuario("123");
    }

    @Test
    void deveGerarTokenComSucesso() {
        String token = jwtService.gerarToken(usuario);
        assertNotNull(token);
        assertTrue(token.startsWith("ey"), "Token JWT deve começar com 'ey' ");
    }

    @Test
    void deveExtrairNomeDoUsuarioDoToken() {
        String token = jwtService.gerarToken(usuario);
        String nomeExtraido = jwtService.obterNomeUsuario(token);
        assertEquals(usuario.getNomeUsuario(),nomeExtraido);
    }

    @Test
    void deveValidarTokenComSucesso() {
        String token = jwtService.gerarToken(usuario);
        boolean valido = jwtService.validarToken(token, usuario);
        assertTrue(valido, "Token deveria ser valido para o usuario");
    }
}
