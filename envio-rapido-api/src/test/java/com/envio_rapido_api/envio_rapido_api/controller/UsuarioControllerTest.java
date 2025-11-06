package com.envio_rapido_api.envio_rapido_api.controller;


import com.envio_rapido_api.envio_rapido_api.dto.UsuarioRequestDTO;
import com.envio_rapido_api.envio_rapido_api.dto.UsuarioResponseDTO;
import com.envio_rapido_api.envio_rapido_api.model.Usuario;
import com.envio_rapido_api.envio_rapido_api.security.JwtService;
import com.envio_rapido_api.envio_rapido_api.service.UsuarioService;
import com.fasterxml.jackson.databind.ObjectMapper;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.mockito.Mockito;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.WebMvcTest;
import org.springframework.test.context.bean.override.mockito.MockitoBean;
import org.springframework.http.MediaType;
import org.springframework.test.web.servlet.MockMvc;
import static org.mockito.ArgumentMatchers.any;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.jsonPath;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

@WebMvcTest(UsuarioController.class)
public class UsuarioControllerTest {

    private final JwtService jwtService;

    @Autowired
    private MockMvc mockMvc;

    @MockitoBean
    private UsuarioService usuarioService;

    @Autowired
    private ObjectMapper objectMapper;

    private UsuarioRequestDTO requestDTO;
    private UsuarioResponseDTO responseDTO;

    public UsuarioControllerTest(JwtService jwtService) {
        this.jwtService = jwtService;
    }

    @BeforeEach
    void setup() {

        requestDTO = new UsuarioRequestDTO();
        requestDTO.setNomeUsuario("Marcelo");
        requestDTO.setSenha("123456");

        responseDTO = new UsuarioResponseDTO();
        responseDTO.setId(1L);
        responseDTO.setNomeUsuario("marcelo@email.com");
        responseDTO.setToken("fake-jwt-token");
    }

    @Test
    void deveRegistrarUsuarioComSucesso() throws Exception {
        Mockito.when(usuarioService.criarUsuario(any(UsuarioRequestDTO.class)))
                .thenReturn(responseDTO);

        mockMvc.perform(post("/auth/register")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(objectMapper.writeValueAsString(requestDTO)))
                .andExpect(status().isCreated())
                .andExpect(jsonPath("$.id").value(1L))
                .andExpect(jsonPath("$.email").value("marcelo@email.com"))
                .andExpect(jsonPath("$.token").value("fake-jwt-token"));
    }

    @Test
    void deveAutenticarUsuarioComSucesso() throws Exception {
        Usuario usuario = new Usuario();
        usuario.setNomeUsuario("marcelo");
        usuario.setSenhaUsuario("123");

        Mockito.when(usuarioService.autenticarUsuario(any()))
                .thenReturn(usuario);

        Mockito.when(jwtService.gerarToken(usuario))
                .thenReturn("fake-jwt-token");

        mockMvc.perform(post("/auth/login")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(objectMapper.writeValueAsString(requestDTO)))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.token").value("fake-jwt-token"))
                .andExpect(jsonPath("$.email").value("marcelo@email.com"));
    }
}
