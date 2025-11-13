package com.envio_rapido_api.envio_rapido_api.service;

import com.envio_rapido_api.envio_rapido_api.dto.LoginDTO;
import com.envio_rapido_api.envio_rapido_api.dto.UsuarioRequestDTO;
import com.envio_rapido_api.envio_rapido_api.dto.UsuarioResponseDTO;
import com.envio_rapido_api.envio_rapido_api.exception.RecursoNaoEncontradoException;
import com.envio_rapido_api.envio_rapido_api.exception.RequisicaoInvalidaException;
import com.envio_rapido_api.envio_rapido_api.model.Usuario;
import com.envio_rapido_api.envio_rapido_api.repository.UsuarioRepository;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.security.crypto.password.PasswordEncoder;

import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.ArgumentMatchers.anyString;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
@DisplayName("Testes do UsuarioService")
public class UsuarioServiceTest {

    @Mock
    private UsuarioRepository usuarioRepository;

    @Mock
    private PasswordEncoder passwordEncoder;

    @InjectMocks
    private UsuarioService usuarioService;

    private UsuarioRequestDTO requestDTO;
    private Usuario usuario;

    @BeforeEach
    void setup() {
        requestDTO = new UsuarioRequestDTO();
        requestDTO.setNomeUsuario("Marcelo");
        requestDTO.setSenha("123");

        usuario = new Usuario();
        usuario.setId(1L);
        usuario.setNomeUsuario("marcelo");
        usuario.setSenhaUsuario("senha-encriptada");
    }

    @Test
    @DisplayName("Deve criar usuário com sucesso")
    void deveCriarUsuarioComSucesso() {

        when(usuarioRepository.findByNomeUsuario(anyString())).thenReturn(Optional.empty());
        when(passwordEncoder.encode(anyString())).thenReturn("senha-encriptada");
        when(usuarioRepository.save(any(Usuario.class))).thenReturn(usuario);

        UsuarioResponseDTO resultado = usuarioService.criarUsuario(requestDTO);

        assertNotNull(resultado);
        assertEquals(1L, resultado.getId());
        assertEquals("marcelo", resultado.getNomeUsuario()); // Deve ser lowercase

        verify(usuarioRepository, times(1)).findByNomeUsuario("marcelo");
        verify(passwordEncoder, times(1)).encode("123");
        verify(usuarioRepository, times(1)).save(any(Usuario.class));
    }

    @Test
    @DisplayName("Deve converter nome do usuário para lowercase ao criar")
    void deveConverterNomeParaLowercaseAoCriar() {

        when(usuarioRepository.findByNomeUsuario("marcelo")).thenReturn(Optional.empty());
        when(passwordEncoder.encode(anyString())).thenReturn("senha-encriptada");
        when(usuarioRepository.save(any(Usuario.class))).thenReturn(usuario);

        UsuarioResponseDTO resultado = usuarioService.criarUsuario(requestDTO);

        assertEquals("marcelo", resultado.getNomeUsuario());
        verify(usuarioRepository).findByNomeUsuario("marcelo"); // Verifica que buscou em lowercase
    }

    @Test
    @DisplayName("Deve lançar exceção ao criar usuário duplicado")
    void deveLancarExcecaoAoCriarUsuarioDuplicado() {

        when(usuarioRepository.findByNomeUsuario("marcelo")).thenReturn(Optional.of(usuario));

        RequisicaoInvalidaException exception = assertThrows(
                RequisicaoInvalidaException.class,
                () -> usuarioService.criarUsuario(requestDTO)
        );

        assertEquals("Usuário já cadastrado", exception.getMessage());
        verify(usuarioRepository, times(1)).findByNomeUsuario("marcelo");
        verify(usuarioRepository, never()).save(any(Usuario.class));
    }

    @Test
    @DisplayName("Deve encriptar senha ao criar usuário")
    void deveEncriptarSenhaAoCriarUsuario() {

        when(usuarioRepository.findByNomeUsuario(anyString())).thenReturn(Optional.empty());
        when(passwordEncoder.encode("123")).thenReturn("senha-super-encriptada");
        when(usuarioRepository.save(any(Usuario.class))).thenReturn(usuario);

        usuarioService.criarUsuario(requestDTO);

        verify(passwordEncoder).encode("123");
    }

    @Test
    @DisplayName("Deve buscar usuário por nome com sucesso")
    void deveBuscarUsuarioPorNomeComSucesso() {

        when(usuarioRepository.findByNomeUsuario("marcelo")).thenReturn(Optional.of(usuario));

        Usuario resultado = usuarioService.buscarPorNome("marcelo");

        assertNotNull(resultado);
        assertEquals("marcelo", resultado.getNomeUsuario());
        verify(usuarioRepository, times(1)).findByNomeUsuario("marcelo");
    }

    @Test
    @DisplayName("Deve lançar exceção ao buscar usuário inexistente")
    void deveLancarExcecaoAoBuscarUsuarioInexistente() {

        when(usuarioRepository.findByNomeUsuario("inexistente")).thenReturn(Optional.empty());

        assertThrows(RecursoNaoEncontradoException.class,
                () -> usuarioService.buscarPorNome("inexistente"));
    }

    @Test
    @DisplayName("Deve autenticar usuário com credenciais válidas")
    void deveAutenticarUsuarioComCredenciaisValidas() {

        LoginDTO loginDTO = new LoginDTO();
        loginDTO.setNomeUsuario("Marcelo");
        loginDTO.setSenha("123");

        when(usuarioRepository.findByNomeUsuario("marcelo")).thenReturn(Optional.of(usuario));
        when(passwordEncoder.matches("123", "senha-encriptada")).thenReturn(true);

        Usuario resultado = usuarioService.autenticarUsuario(loginDTO);

        assertNotNull(resultado);
        assertEquals("marcelo", resultado.getNomeUsuario());
        verify(passwordEncoder, times(1)).matches("123", "senha-encriptada");
    }

    @Test
    @DisplayName("Deve lançar exceção ao autenticar com usuário inexistente")
    void deveLancarExcecaoAoAutenticarComUsuarioInexistente() {

        LoginDTO loginDTO = new LoginDTO();
        loginDTO.setNomeUsuario("inexistente");
        loginDTO.setSenha("123");

        when(usuarioRepository.findByNomeUsuario("inexistente")).thenReturn(Optional.empty());

        assertThrows(UsernameNotFoundException.class,
                () -> usuarioService.autenticarUsuario(loginDTO));
    }

    @Test
    @DisplayName("Deve lançar exceção ao autenticar com senha inválida")
    void deveLancarExcecaoAoAutenticarComSenhaInvalida() {

        LoginDTO loginDTO = new LoginDTO();
        loginDTO.setNomeUsuario("Marcelo");
        loginDTO.setSenha("senha-errada");

        when(usuarioRepository.findByNomeUsuario("marcelo")).thenReturn(Optional.of(usuario));
        when(passwordEncoder.matches("senha-errada", "senha-encriptada")).thenReturn(false);

        RequisicaoInvalidaException exception = assertThrows(
                RequisicaoInvalidaException.class,
                () -> usuarioService.autenticarUsuario(loginDTO)
        );

        assertEquals("Senha inválida", exception.getMessage());
    }

    @Test
    @DisplayName("Deve converter nome para lowercase ao autenticar")
    void deveConverterNomeParaLowercaseAoAutenticar() {

        LoginDTO loginDTO = new LoginDTO();
        loginDTO.setNomeUsuario("MARCELO");
        loginDTO.setSenha("123");

        when(usuarioRepository.findByNomeUsuario("marcelo")).thenReturn(Optional.of(usuario));
        when(passwordEncoder.matches("123", "senha-encriptada")).thenReturn(true);

        usuarioService.autenticarUsuario(loginDTO);

        verify(usuarioRepository).findByNomeUsuario("marcelo");
    }

    @Test
    @DisplayName("Deve carregar UserDetails por username")
    void deveCarregarUserDetailsPorUsername() {

        when(usuarioRepository.findByNomeUsuario("marcelo")).thenReturn(Optional.of(usuario));

        UserDetails resultado = usuarioService.loadUserByUsername("marcelo");

        assertNotNull(resultado);
        assertEquals("marcelo", resultado.getUsername());
        assertTrue(resultado instanceof Usuario);
    }

    @Test
    @DisplayName("Deve lançar exceção ao carregar UserDetails de usuário inexistente")
    void deveLancarExcecaoAoCarregarUserDetailsInexistente() {

        when(usuarioRepository.findByNomeUsuario("inexistente")).thenReturn(Optional.empty());

        UsernameNotFoundException exception = assertThrows(
                UsernameNotFoundException.class,
                () -> usuarioService.loadUserByUsername("inexistente")
        );

        assertTrue(exception.getMessage().contains("Usuário não encontrado"));
    }
}
