package com.envio_rapido_api.envio_rapido_api.security;

import com.envio_rapido_api.envio_rapido_api.model.Usuario;
import com.envio_rapido_api.envio_rapido_api.service.UsuarioService;
import jakarta.servlet.FilterChain;
import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.MockitoAnnotations;
import org.springframework.security.core.context.SecurityContextHolder;

import java.io.IOException;

import static org.mockito.Mockito.*;
import static org.junit.jupiter.api.Assertions.*;

class JwtFilterTest {

    @Mock
    private JwtService jwtService;

    @Mock
    private UsuarioService usuarioService;

    @Mock
    private HttpServletRequest request;

    @Mock
    private HttpServletResponse response;

    @Mock
    private FilterChain filterChain;

    @InjectMocks
    private JwtFilter jwtFilter;

    private Usuario usuario;

    @BeforeEach
    void setup() {
        MockitoAnnotations.openMocks(this);
        usuario = new Usuario();
        usuario.setNomeUsuario("marcelo");
        usuario.setSenhaUsuario("123");
        SecurityContextHolder.clearContext();
    }

    @Test
    void deveAutenticarUsuarioQuandoTokenValido() throws ServletException, IOException {
        String token = "Bearer fakeToken";

        when(request.getHeader("Authorization")).thenReturn(token);
        when(jwtService.obterNomeUsuario("fakeToken")).thenReturn("marcelo");
        when(usuarioService.loadUserByUsername("marcelo")).thenReturn(usuario);
        when(jwtService.validarToken("fakeToken", usuario)).thenReturn(true);

        jwtFilter.doFilterInternal(request, response, filterChain);

        assertNotNull(SecurityContextHolder.getContext().getAuthentication(),
                "Deveria existir uma autenticação válida no contexto");
        verify(filterChain, times(1)).doFilter(request, response);
    }

    @Test
    void naoDeveAutenticarUsuarioQuandoTokenInvalido() throws ServletException, IOException {
        String token = "Bearer invalidToken";

        when(request.getHeader("Authorization")).thenReturn(token);
        when(jwtService.obterNomeUsuario("invalidToken")).thenReturn("marcelo");
        when(usuarioService.loadUserByUsername("marcelo")).thenReturn(usuario);
        when(jwtService.validarToken("invalidToken", usuario)).thenReturn(false);

        jwtFilter.doFilterInternal(request, response, filterChain);

        assertNull(SecurityContextHolder.getContext().getAuthentication(),
                "Não deveria haver autenticação no contexto");
        verify(filterChain, times(1)).doFilter(request, response);
    }
}
