package com.envio_rapido_api.envio_rapido_api.model;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.springframework.security.core.GrantedAuthority;

import java.util.Collection;

import static org.junit.jupiter.api.Assertions.*;

@DisplayName("Testes do modelo Usuario")
class UsuarioTest {

    private Usuario usuario;

    @BeforeEach
    void setUp() {
        usuario = new Usuario();
    }

    @Test
    @DisplayName("Deve criar usuário com construtor padrão")
    void deveCriarUsuarioComConstrutorPadrao() {

        Usuario novoUsuario = new Usuario();

        assertNotNull(novoUsuario);
        assertNull(novoUsuario.getId());
        assertNull(novoUsuario.getNomeUsuario());
        assertNull(novoUsuario.getSenhaUsuario());
    }

    @Test
    @DisplayName("Deve definir e obter ID")
    void deveDefinirEObterId() {

        Long id = 1L;

        usuario.setId(id);

        assertEquals(id, usuario.getId());
    }

    @Test
    @DisplayName("Deve definir e obter nome de usuário")
    void deveDefinirEObterNomeUsuario() {

        String nome = "joao.silva";

        usuario.setNomeUsuario(nome);

        assertEquals(nome, usuario.getNomeUsuario());
    }

    @Test
    @DisplayName("Deve definir e obter senha de usuário")
    void deveDefinirEObterSenhaUsuario() {

        String senha = "senha123";

        usuario.setSenhaUsuario(senha);

        assertEquals(senha, usuario.getSenhaUsuario());
    }

    @Test
    @DisplayName("Deve implementar UserDetails - getUsername")
    void deveImplementarUserDetailsGetUsername() {

        String nome = "joao.silva";
        usuario.setNomeUsuario(nome);

        String username = usuario.getUsername();

        assertEquals(nome, username);
    }

    @Test
    @DisplayName("Deve implementar UserDetails - getPassword")
    void deveImplementarUserDetailsGetPassword() {

        String senha = "senha123";
        usuario.setSenhaUsuario(senha);

        String password = usuario.getPassword();

        assertEquals(senha, password);
    }

    @Test
    @DisplayName("Deve retornar lista vazia de authorities")
    void deveRetornarListaVaziaDeAuthorities() {

        Collection<? extends GrantedAuthority> authorities = usuario.getAuthorities();

        assertNotNull(authorities);
        assertTrue(authorities.isEmpty());
    }

    @Test
    @DisplayName("Deve retornar true para isAccountNonExpired")
    void deveRetornarTrueParaIsAccountNonExpired() {

        assertTrue(usuario.isAccountNonExpired());
    }

    @Test
    @DisplayName("Deve retornar true para isAccountNonLocked")
    void deveRetornarTrueParaIsAccountNonLocked() {

        assertTrue(usuario.isAccountNonLocked());
    }

    @Test
    @DisplayName("Deve retornar true para isCredentialsNonExpired")
    void deveRetornarTrueParaIsCredentialsNonExpired() {

        assertTrue(usuario.isCredentialsNonExpired());
    }

    @Test
    @DisplayName("Deve retornar true para isEnabled")
    void deveRetornarTrueParaIsEnabled() {

        assertTrue(usuario.isEnabled());
    }

    @Test
    @DisplayName("Deve criar usuário completo com todos os dados")
    void deveCriarUsuarioCompletoComTodosOsDados() {

        usuario.setId(1L);
        usuario.setNomeUsuario("joao.silva");
        usuario.setSenhaUsuario("senha123");

        assertNotNull(usuario);
        assertEquals(1L, usuario.getId());
        assertEquals("joao.silva", usuario.getNomeUsuario());
        assertEquals("senha123", usuario.getSenhaUsuario());
        assertEquals("joao.silva", usuario.getUsername());
        assertEquals("senha123", usuario.getPassword());
        assertTrue(usuario.isAccountNonExpired());
        assertTrue(usuario.isAccountNonLocked());
        assertTrue(usuario.isCredentialsNonExpired());
        assertTrue(usuario.isEnabled());
    }

    @Test
    @DisplayName("Deve permitir alterar dados do usuário")
    void devePermitirAlterarDadosDoUsuario() {

        usuario.setNomeUsuario("nome1");
        usuario.setSenhaUsuario("senha1");

        usuario.setNomeUsuario("nome2");
        usuario.setSenhaUsuario("senha2");

        assertEquals("nome2", usuario.getNomeUsuario());
        assertEquals("senha2", usuario.getSenhaUsuario());
    }
}
