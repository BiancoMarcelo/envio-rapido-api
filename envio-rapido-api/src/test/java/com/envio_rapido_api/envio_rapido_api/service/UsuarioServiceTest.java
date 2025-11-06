package com.envio_rapido_api.envio_rapido_api.service;

import com.envio_rapido_api.envio_rapido_api.dto.UsuarioRequestDTO;
import com.envio_rapido_api.envio_rapido_api.dto.UsuarioResponseDTO;
import com.envio_rapido_api.envio_rapido_api.exception.RequisicaoInvalidaException;
import com.envio_rapido_api.envio_rapido_api.model.Usuario;
import com.envio_rapido_api.envio_rapido_api.repository.UsuarioRepository;
import com.envio_rapido_api.envio_rapido_api.security.JwtService;
import com.fasterxml.jackson.databind.ObjectMapper;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.Mockito;
import org.mockito.MockitoAnnotations;
import org.mockito.junit.jupiter.MockitoExtension;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.MediaType;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.test.web.servlet.MockMvc;
import java.util.Optional;
import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.mockito.ArgumentMatchers.any;
import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.jsonPath;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;
import com.fasterxml.jackson.databind.ObjectMapper;
import org.springframework.util.Assert;

@ExtendWith(MockitoExtension.class)
public class UsuarioServiceTest {

    @Mock
    private UsuarioRepository usuarioRepository;

    @Mock
    private JwtService jwtService;

    @Mock
    private PasswordEncoder passwordEncoder;

    @InjectMocks
    private UsuarioService usuarioService;

    private UsuarioRequestDTO requestDTO;

    @BeforeEach
    void setup() {

        requestDTO = new UsuarioRequestDTO();
        requestDTO.setNomeUsuario("marcelo");
        requestDTO.setSenha("123");
    }

    @Test
    void deveCriarUsuarioComSucesso() throws Exception{
        Usuario usuario = requestDTO.toEntity();
        usuario.setId(1L);

        when(usuarioRepository.save(any(Usuario.class))).thenReturn(usuario);
        when(jwtService.gerarToken(any(Usuario.class))).thenReturn("fake-jwt-token");

        UsuarioResponseDTO resultado = usuarioService.criarUsuario(requestDTO);

        assertNotNull(resultado);
        assertEquals("marcelo", resultado.getNomeUsuario());
        assertEquals("fake-jwt-token", resultado.getToken());

    }

    @Test
    void deveLancarExcecaoAoCriarUsuarioDuplicado() {
        UsuarioRequestDTO requestDTO = new UsuarioRequestDTO();
        requestDTO.setNomeUsuario("marcelo");
        requestDTO.setSenha("123");

        Usuario usuarioModel = requestDTO.toEntity();

        when(usuarioRepository.encontrarPorNomeDeUsuario("marcelo"))
                .thenReturn(Optional.of(usuarioModel));

        assertThrows(RequisicaoInvalidaException.class, () -> {
            usuarioService.criarUsuario(requestDTO);

        });
    }

    @Test
    void deveBuscarUsuarioPorNome() {
        Usuario usuario = new Usuario();
        usuario.setNomeUsuario("marcelo");
        when(usuarioRepository.encontrarPorNomeDeUsuario("marcelo"))
                .thenReturn(Optional.of(usuario));

        Usuario resultado = usuarioService.buscarPorNome("marcelo");

        assertNotNull(resultado);
        assertEquals("marcelo", resultado.getNomeUsuario());
    }
}
