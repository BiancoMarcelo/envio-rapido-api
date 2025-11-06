package com.envio_rapido_api.envio_rapido_api.service;

import com.envio_rapido_api.envio_rapido_api.dto.EnvioRequestDTO;
import com.envio_rapido_api.envio_rapido_api.dto.EnvioResponseDTO;
import com.envio_rapido_api.envio_rapido_api.exception.RecursoNaoEncontradoException;
import com.envio_rapido_api.envio_rapido_api.model.Envio;
import com.envio_rapido_api.envio_rapido_api.model.Usuario;
import com.envio_rapido_api.envio_rapido_api.repository.EnvioRepository;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.MockitoAnnotations;
import org.modelmapper.ModelMapper;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.context.SecurityContextHolder;

import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

public class EnvioServiceTest {

    @Mock
    private EnvioRepository envioRepository;

    @Mock
    private ModelMapper modelMapper;

    @InjectMocks
    private EnvioService envioService;

    private Envio envio;
    private EnvioRequestDTO requestDTO;
    private EnvioResponseDTO responseDTO;

    @BeforeEach
    void setup() {
        MockitoAnnotations.openMocks(this);
        Usuario usuarioAutenticado = new Usuario();
        usuarioAutenticado.setNomeUsuario("marcelo");
        UsernamePasswordAuthenticationToken tokenDeAutenticacao =
                new UsernamePasswordAuthenticationToken(usuarioAutenticado,
                        null, usuarioAutenticado.getAuthorities());
        SecurityContextHolder.getContext().setAuthentication(tokenDeAutenticacao);
        envio = new Envio();
        envio.setId(1L);
        envio.setNomeRemetente("Marcelo");
        envio.setCepOrigem("13060074");
        envio.setCepDestino("02460070");
        envio.setAlturaCaixa(10);
        envio.setLarguraCaixa(5);
        envio.setComprimentoCaixa(5);

        requestDTO = new EnvioRequestDTO();
        requestDTO.setNomeRemetente("Marcelo");
        requestDTO.setAlturaCaixa(10);
        requestDTO.setLarguraCaixa(5);
        requestDTO.setComprimentoCaixa(5);
        requestDTO.setCepDestino("13060074");
        requestDTO.setCepOrigem("02460070");

        responseDTO = new EnvioResponseDTO();
        responseDTO.setId(1L);
        responseDTO.setNomeRemetente("Marcelo");
        responseDTO.setAlturaCaixa(10);
        responseDTO.setLarguraCaixa(5);
        responseDTO.setComprimentoCaixa(5);
        responseDTO.setCepDestino("13060074");
        responseDTO.setCepOrigem("02460070");

        System.out.println("Setup executado - responseDTO criado: " + responseDTO);
    }

    @Test
    void deveCriarEnvioComSucesso() {
        when(modelMapper.map(requestDTO, Envio.class)).thenReturn(envio);
        when(envioRepository.save(envio)).thenReturn(envio);
        when(modelMapper.map(envio, EnvioResponseDTO.class)).thenReturn(responseDTO);

        EnvioResponseDTO result = envioService.criarEnvio(requestDTO);

        assertNotNull(result);
        assertEquals("Marcelo", result.getNomeRemetente());
        verify(envioRepository, times(1)).save(envio);
    }

    @Test
    void deveAtualizarEnvioComSucesso() {
        when(envioRepository.findById(1L)).thenReturn(Optional.of(envio));
        when(envioRepository.save(envio)).thenReturn(envio);
        when(modelMapper.map(envio, EnvioResponseDTO.class)).thenReturn(responseDTO);
        EnvioResponseDTO result = envioService.atualizarEnvio(1L, requestDTO);
        assertNotNull(result);
        verify(envioRepository, times(1)).save(envio);
    }

    @Test
    void deveLancarExcecaoQuandoEnvioNaoEncontradoAoAtualizar() {
        when(envioRepository.findById(99L)).thenReturn(Optional.empty());

        assertThrows(RecursoNaoEncontradoException.class,
                () -> envioService.atualizarEnvio(99L, requestDTO));
    }

    @Test
    void deveDeletarEnvioComSucesso() {
        when(envioRepository.findById(1L)).thenReturn(Optional.of(envio));

        envioService.deletarEnvio(1L);

        verify(envioRepository, times(1)).delete(envio);
    }

    @Test
    void deveLancarExcecaoQuandoEnvioNaoEncontradoAoDeletar() {
        when(envioRepository.findById(99L)).thenReturn(Optional.empty());

        assertThrows(RecursoNaoEncontradoException.class,
                () -> envioService.deletarEnvio(99L));
    }

    @AfterEach
    void limparContexto() {
        SecurityContextHolder.clearContext();
    }
}
