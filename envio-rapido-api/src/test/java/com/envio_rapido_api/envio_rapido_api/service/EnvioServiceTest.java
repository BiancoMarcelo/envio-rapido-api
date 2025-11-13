package com.envio_rapido_api.envio_rapido_api.service;

import com.envio_rapido_api.envio_rapido_api.dto.EnvioRequestDTO;
import com.envio_rapido_api.envio_rapido_api.dto.EnvioResponseDTO;
import com.envio_rapido_api.envio_rapido_api.dto.FreteResponseDTO;
import com.envio_rapido_api.envio_rapido_api.exception.RecursoNaoEncontradoException;
import com.envio_rapido_api.envio_rapido_api.mapper.EnvioMapper;
import com.envio_rapido_api.envio_rapido_api.model.Envio;
import com.envio_rapido_api.envio_rapido_api.model.Usuario;
import com.envio_rapido_api.envio_rapido_api.repository.EnvioRepository;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.context.SecurityContextHolder;

import java.util.Arrays;
import java.util.List;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
@DisplayName("Testes do EnvioService")
public class EnvioServiceTest {

    @Mock
    private EnvioRepository envioRepository;

    @Mock
    private FreteService freteService;

    @Mock
    private EnvioMapper envioMapper;

    @InjectMocks
    private EnvioService envioService;

    private Envio envio;
    private EnvioRequestDTO requestDTO;
    private EnvioResponseDTO responseDTO;
    private FreteResponseDTO freteResponseDTO;
    private Usuario usuarioAutenticado;

    @BeforeEach
    void setup() {

        usuarioAutenticado = new Usuario();
        usuarioAutenticado.setId(1L);
        usuarioAutenticado.setNomeUsuario("marcelo");

        UsernamePasswordAuthenticationToken authentication =
                new UsernamePasswordAuthenticationToken(usuarioAutenticado, null, usuarioAutenticado.getAuthorities());
        SecurityContextHolder.getContext().setAuthentication(authentication);

        envio = new Envio();
        envio.setId(1L);
        envio.setNomeRemetente("Marcelo");
        envio.setCepOrigem("13060-074");
        envio.setCepDestino("02460-070");
        envio.setAlturaCaixa(10.0);
        envio.setLarguraCaixa(5.0);
        envio.setComprimentoCaixa(5.0);
        envio.setUsuario(usuarioAutenticado);
        envio.setValorPAC(25.50);
        envio.setPrazoPAC(5);

        requestDTO = new EnvioRequestDTO();
        requestDTO.setNomeRemetente("Marcelo");
        requestDTO.setAlturaCaixa(10.0);
        requestDTO.setLarguraCaixa(5.0);
        requestDTO.setComprimentoCaixa(5.0);
        requestDTO.setCepDestino("13060-074");
        requestDTO.setCepOrigem("02460-070");

        responseDTO = new EnvioResponseDTO();
        responseDTO.setId(1L);
        responseDTO.setNomeRemetente("Marcelo");
        responseDTO.setAlturaCaixa(10.0);
        responseDTO.setLarguraCaixa(5.0);
        responseDTO.setComprimentoCaixa(5.0);
        responseDTO.setCepDestino("13060-074");
        responseDTO.setCepOrigem("02460-070");

        freteResponseDTO = new FreteResponseDTO();
        freteResponseDTO.setMensagem("Cálculo realizado com sucesso");
        FreteResponseDTO.FreteInfo freteInfo = new FreteResponseDTO.FreteInfo();
        freteInfo.setValorPAC(25.50);
        freteInfo.setPrazoPAC(5);
        freteResponseDTO.setFrete(freteInfo);
    }

    @Test
    @DisplayName("Deve criar envio com sucesso")
    void deveCriarEnvioComSucesso() {

        when(freteService.calcularFrete(any(EnvioRequestDTO.class))).thenReturn(freteResponseDTO);
        when(envioMapper.toEntity(any(EnvioRequestDTO.class))).thenReturn(envio);
        when(envioRepository.save(any(Envio.class))).thenReturn(envio);
        when(envioMapper.toResponseDTO(any(Envio.class))).thenReturn(responseDTO);

        EnvioResponseDTO result = envioService.criarEnvio(requestDTO);

        assertNotNull(result);
        assertEquals("Marcelo", result.getNomeRemetente());
        verify(freteService, times(1)).calcularFrete(any(EnvioRequestDTO.class));
        verify(envioRepository, times(1)).save(any(Envio.class));
        verify(envioMapper, times(1)).toEntity(any(EnvioRequestDTO.class));
        verify(envioMapper, times(1)).toResponseDTO(any(Envio.class));
    }

    @Test
    @DisplayName("Deve retornar mensagem de erro quando CEP for inválido")
    void deveRetornarMensagemDeErroQuandoCepInvalido() {

        FreteResponseDTO freteComErro = new FreteResponseDTO();
        freteComErro.setMensagem("CEP inválido");

        when(freteService.calcularFrete(any(EnvioRequestDTO.class))).thenReturn(freteComErro);

        EnvioResponseDTO result = envioService.criarEnvio(requestDTO);

        assertNotNull(result);
        assertEquals("CEP inválido", result.getMensagem());
        verify(envioRepository, never()).save(any(Envio.class));
    }

    @Test
    @DisplayName("Deve listar todos os envios do usuário logado")
    void deveListarTodosEnviosDoUsuarioLogado() {

        Envio envio2 = new Envio();
        envio2.setId(2L);
        envio2.setNomeRemetente("João");

        List<Envio> envios = Arrays.asList(envio, envio2);

        EnvioResponseDTO responseDTO2 = new EnvioResponseDTO();
        responseDTO2.setId(2L);
        responseDTO2.setNomeRemetente("João");

        when(envioRepository.findByUsuario(any(Usuario.class))).thenReturn(envios);
        when(envioMapper.toResponseDTO(envio)).thenReturn(responseDTO);
        when(envioMapper.toResponseDTO(envio2)).thenReturn(responseDTO2);

        List<EnvioResponseDTO> result = envioService.listarEnvios();

        assertNotNull(result);
        assertEquals(2, result.size());
        assertEquals("Marcelo", result.get(0).getNomeRemetente());
        assertEquals("João", result.get(1).getNomeRemetente());
        verify(envioRepository, times(1)).findByUsuario(usuarioAutenticado);
    }

    @Test
    @DisplayName("Deve listar envio por ID com sucesso")
    void deveListarEnvioPorIdComSucesso() {

        when(envioRepository.findById(1L)).thenReturn(Optional.of(envio));
        when(envioMapper.toResponseDTO(envio)).thenReturn(responseDTO);

        EnvioResponseDTO result = envioService.listarEnvioPorId(1L);

        assertNotNull(result);
        assertEquals(1L, result.getId());
        assertEquals("Marcelo", result.getNomeRemetente());
        verify(envioRepository, times(1)).findById(1L);
    }

    @Test
    @DisplayName("Deve lançar exceção ao buscar envio inexistente por ID")
    void deveLancarExcecaoAoBuscarEnvioInexistentePorId() {

        when(envioRepository.findById(99L)).thenReturn(Optional.empty());

        RecursoNaoEncontradoException exception = assertThrows(
                RecursoNaoEncontradoException.class,
                () -> envioService.listarEnvioPorId(99L)
        );

        assertTrue(exception.getMessage().contains("Envio não encontrado com ID: 99"));
    }

    @Test
    @DisplayName("Deve atualizar envio com sucesso")
    void deveAtualizarEnvioComSucesso() {

        when(envioRepository.findById(1L)).thenReturn(Optional.of(envio));
        when(envioRepository.save(any(Envio.class))).thenReturn(envio);
        when(envioMapper.toResponseDTO(envio)).thenReturn(responseDTO);

        EnvioResponseDTO result = envioService.atualizarEnvio(1L, requestDTO);

        assertNotNull(result);
        assertEquals(1L, result.getId());
        verify(envioMapper, times(1)).updateEntityFromDTO(requestDTO, envio);
        verify(envioRepository, times(1)).save(envio);
    }

    @Test
    @DisplayName("Deve lançar exceção ao tentar atualizar envio inexistente")
    void deveLancarExcecaoAoTentarAtualizarEnvioInexistente() {

        when(envioRepository.findById(99L)).thenReturn(Optional.empty());

        assertThrows(RecursoNaoEncontradoException.class,
                () -> envioService.atualizarEnvio(99L, requestDTO));

        verify(envioRepository, never()).save(any(Envio.class));
    }

    @Test
    @DisplayName("Deve deletar envio com sucesso")
    void deveDeletarEnvioComSucesso() {

        when(envioRepository.findById(1L)).thenReturn(Optional.of(envio));

        envioService.deletarEnvio(1L);

        verify(envioRepository, times(1)).findById(1L);
        verify(envioRepository, times(1)).delete(envio);
    }

    @Test
    @DisplayName("Deve lançar exceção ao tentar deletar envio inexistente")
    void deveLancarExcecaoAoTentarDeletarEnvioInexistente() {

        when(envioRepository.findById(99L)).thenReturn(Optional.empty());

        assertThrows(RecursoNaoEncontradoException.class,
                () -> envioService.deletarEnvio(99L));

        verify(envioRepository, never()).delete(any(Envio.class));
    }

    @AfterEach
    void limparContexto() {
        SecurityContextHolder.clearContext();
    }
}