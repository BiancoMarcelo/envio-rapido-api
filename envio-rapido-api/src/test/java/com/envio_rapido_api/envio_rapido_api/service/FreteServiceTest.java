package com.envio_rapido_api.envio_rapido_api.service;

import com.envio_rapido_api.envio_rapido_api.client.MelhorEnvioClient;
import com.envio_rapido_api.envio_rapido_api.client.MelhorEnvioRequest;
import com.envio_rapido_api.envio_rapido_api.client.MelhorEnvioResponse;
import com.envio_rapido_api.envio_rapido_api.dto.EnvioRequestDTO;
import com.envio_rapido_api.envio_rapido_api.dto.FreteResponseDTO;
import com.envio_rapido_api.envio_rapido_api.exception.RequisicaoInvalidaException;
import com.envio_rapido_api.envio_rapido_api.mapper.FreteMapper;
import com.envio_rapido_api.envio_rapido_api.util.CepUtils;
import com.envio_rapido_api.envio_rapido_api.validator.ValidacaoCep;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.ArgumentMatchers.anyString;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
@DisplayName("Testes do FreteService")
public class FreteServiceTest {

    @Mock
    private MelhorEnvioClient melhorEnvioClient;

    @Mock
    private FreteMapper freteMapper;

    @Mock
    private ValidacaoCep validacaoCep;

    @Mock
    private CepUtils cepUtils;

    @Mock
    private FretePublisher fretePublisher;

    @InjectMocks
    private FreteService freteService;

    private EnvioRequestDTO requestDTO;
    private FreteResponseDTO freteResponseDTO;
    private List<MelhorEnvioResponse> respostasApi;

    @BeforeEach
    void setup() {

        requestDTO = new EnvioRequestDTO();
        requestDTO.setNomeRemetente("João Silva");
        requestDTO.setCepOrigem("01310-100");
        requestDTO.setCepDestino("04547-130");
        requestDTO.setAlturaCaixa(10.0);
        requestDTO.setLarguraCaixa(15.0);
        requestDTO.setComprimentoCaixa(20.0);

        freteResponseDTO = new FreteResponseDTO();
        freteResponseDTO.setMensagem("Cálculo de frete realizado com sucesso.");
        FreteResponseDTO.FreteInfo freteInfo = new FreteResponseDTO.FreteInfo();
        freteInfo.setValorPAC(25.50);
        freteInfo.setPrazoPAC(5);
        freteResponseDTO.setFrete(freteInfo);

        MelhorEnvioResponse respostaPAC = new MelhorEnvioResponse();
        respostaPAC.setId(1L);
        respostaPAC.setName("PAC");
        respostaPAC.setPrice("25.50");
        respostaPAC.setDelivery_time(5);

        respostasApi = new ArrayList<>();
        respostasApi.add(respostaPAC);
    }

    private MelhorEnvioRequest criarMelhorEnvioRequestMock() throws Exception {
        MelhorEnvioRequest.From from = new MelhorEnvioRequest.From("01310100");
        MelhorEnvioRequest.To to = new MelhorEnvioRequest.To("04547130");
        MelhorEnvioRequest.Product product = new MelhorEnvioRequest.Product(
                1L, 15.0, 10.0, 20.0, 0.5, 100.0, 1
        );
        MelhorEnvioRequest.Options options = new MelhorEnvioRequest.Options(false, false, false);

        return new MelhorEnvioRequest(from, to, Collections.singletonList(product), options, "1,2");
    }

    @Test
    @DisplayName("Deve calcular frete com sucesso")
    void deveCalcularFreteComSucesso() throws Exception {

        MelhorEnvioRequest mockRequest = criarMelhorEnvioRequestMock();

        when(validacaoCep.limpar(anyString())).thenReturn("01310100", "04547130");
        when(cepUtils.existeNaBase(anyString())).thenReturn(true);
        when(freteMapper.toMelhorEnvioRequest(any(EnvioRequestDTO.class))).thenReturn(mockRequest);
        when(melhorEnvioClient.calcularFrete(any(MelhorEnvioRequest.class))).thenReturn(respostasApi);
        when(freteMapper.toFreteResponseDTO(any(EnvioRequestDTO.class), anyList())).thenReturn(freteResponseDTO);

        FreteResponseDTO resultado = freteService.calcularFrete(requestDTO);

        assertNotNull(resultado);
        assertEquals("Cálculo de frete realizado com sucesso.", resultado.getMensagem());
        assertNotNull(resultado.getFrete());
        assertEquals(25.50, resultado.getFrete().getValorPAC());

        verify(validacaoCep, times(2)).validarOuLancarExcecao(anyString(), anyString());
        verify(cepUtils, times(2)).existeNaBase(anyString());
        verify(melhorEnvioClient, times(1)).calcularFrete(any(MelhorEnvioRequest.class));
        verify(fretePublisher, times(1)).publicarMensagem(any(FreteResponseDTO.class));
    }

    @Test
    @DisplayName("Deve lançar exceção quando CEP de origem for inválido no formato")
    void deveLancarExcecaoQuandoCepOrigemInvalidoNoFormato() throws Exception{

        doThrow(new RequisicaoInvalidaException("CEP inválido"))
                .when(validacaoCep).validarOuLancarExcecao(requestDTO.getCepOrigem(), "origem");

        assertThrows(RequisicaoInvalidaException.class,
                () -> freteService.calcularFrete(requestDTO));

        verify(validacaoCep, times(1)).validarOuLancarExcecao(requestDTO.getCepOrigem(), "origem");
        verify(melhorEnvioClient, never()).calcularFrete(any());
    }

    @Test
    @DisplayName("Deve lançar exceção quando CEP de destino for inválido no formato")
    void deveLancarExcecaoQuandoCepDestinoInvalidoNoFormato() throws Exception{

        doThrow(new RequisicaoInvalidaException("CEP inválido"))
                .when(validacaoCep).validarOuLancarExcecao(anyString(), anyString());

        assertThrows(RequisicaoInvalidaException.class,
                () -> freteService.calcularFrete(requestDTO));

        verify(melhorEnvioClient, never()).calcularFrete(any());
    }

    @Test
    @DisplayName("Deve lançar exceção quando CEP de origem não existir na base dos Correios")
    void deveLancarExcecaoQuandoCepOrigemNaoExistirNaBase()throws Exception {

        when(validacaoCep.limpar(requestDTO.getCepOrigem())).thenReturn("01310100");
        when(cepUtils.existeNaBase("01310100")).thenReturn(false);

        RequisicaoInvalidaException exception = assertThrows(
                RequisicaoInvalidaException.class,
                () -> freteService.calcularFrete(requestDTO)
        );

        assertTrue(exception.getMessage().contains("CEP de origem não encontrado"));
        verify(cepUtils, times(1)).existeNaBase("01310100");
        verify(melhorEnvioClient, never()).calcularFrete(any());
    }

    @Test
    @DisplayName("Deve lançar exceção quando CEP de destino não existir na base dos Correios")
    void deveLancarExcecaoQuandoCepDestinoNaoExistirNaBase() throws Exception {
        when(validacaoCep.limpar(anyString())).thenReturn("01310100", "04547130");
        when(cepUtils.existeNaBase("01310100")).thenReturn(true);
        when(cepUtils.existeNaBase("04547130")).thenReturn(false);

        RequisicaoInvalidaException exception = assertThrows(
                RequisicaoInvalidaException.class,
                () -> freteService.calcularFrete(requestDTO)
        );

        assertTrue(exception.getMessage().contains("CEP de destino não encontrado"));
        verify(melhorEnvioClient, never()).calcularFrete(any());
    }

    @Test
    @DisplayName("Deve retornar mensagem de erro quando ocorrer exceção na API")
    void deveRetornarMensagemDeErroQuandoOcorrerExcecaoNaApi() throws Exception{

        MelhorEnvioRequest mockRequest = criarMelhorEnvioRequestMock();

        when(validacaoCep.limpar(anyString())).thenReturn("01310100", "04547130");
        when(cepUtils.existeNaBase(anyString())).thenReturn(true);
        when(freteMapper.toMelhorEnvioRequest(any(EnvioRequestDTO.class))).thenReturn(mockRequest);
        when(melhorEnvioClient.calcularFrete(any(MelhorEnvioRequest.class)))
                .thenThrow(new RuntimeException("Erro na API"));

        FreteResponseDTO resultado = freteService.calcularFrete(requestDTO);

        assertNotNull(resultado);
        assertTrue(resultado.getMensagem().contains("Erro ao consultar serviço de frete"));
        verify(fretePublisher, never()).publicarMensagem(any());
    }

    @Test
    @DisplayName("Deve não publicar mensagem quando frete for null")
    void deveNaoPublicarMensagemQuandoFreteForNull() throws Exception {

        MelhorEnvioRequest mockRequest = criarMelhorEnvioRequestMock();
        FreteResponseDTO responseComFreteNull = new FreteResponseDTO();
        responseComFreteNull.setFrete(null);
        responseComFreteNull.setMensagem("Nenhum serviço disponível");

        when(validacaoCep.limpar(anyString())).thenReturn("01310100", "04547130");
        when(cepUtils.existeNaBase(anyString())).thenReturn(true);
        when(freteMapper.toMelhorEnvioRequest(any(EnvioRequestDTO.class))).thenReturn(mockRequest);
        when(melhorEnvioClient.calcularFrete(any(MelhorEnvioRequest.class))).thenReturn(respostasApi);
        when(freteMapper.toFreteResponseDTO(any(EnvioRequestDTO.class), anyList())).thenReturn(responseComFreteNull);

        FreteResponseDTO resultado = freteService.calcularFrete(requestDTO);

        assertNotNull(resultado);
        assertNull(resultado.getFrete());
        verify(fretePublisher, never()).publicarMensagem(any(FreteResponseDTO.class));
    }

    @Test
    @DisplayName("Deve validar CEPs mesmo quando tudo está correto")
    void deveValidarCepsMesmoQuandoTudoCorreto() throws Exception{

        MelhorEnvioRequest mockRequest = criarMelhorEnvioRequestMock();

        when(validacaoCep.limpar(anyString())).thenReturn("01310100", "04547130");
        when(cepUtils.existeNaBase(anyString())).thenReturn(true);
        when(freteMapper.toMelhorEnvioRequest(any(EnvioRequestDTO.class))).thenReturn(mockRequest);
        when(melhorEnvioClient.calcularFrete(any(MelhorEnvioRequest.class))).thenReturn(respostasApi);
        when(freteMapper.toFreteResponseDTO(any(EnvioRequestDTO.class), anyList())).thenReturn(freteResponseDTO);

        freteService.calcularFrete(requestDTO);

        verify(validacaoCep).validarOuLancarExcecao(requestDTO.getCepOrigem(), "origem");
        verify(validacaoCep).validarOuLancarExcecao(requestDTO.getCepDestino(), "destino");
        verify(validacaoCep, times(2)).limpar(anyString());
    }

    @Test
    @DisplayName("Deve processar resposta mesmo com lista vazia de serviços")
    void deveProcessarRespostaMesmoComListaVaziaDeServicos() throws Exception{

        MelhorEnvioRequest mockRequest = criarMelhorEnvioRequestMock();
        List<MelhorEnvioResponse> listaVazia = new ArrayList<>();
        FreteResponseDTO responseVazio = new FreteResponseDTO();
        responseVazio.setMensagem("Nenhum serviço disponível");

        when(validacaoCep.limpar(anyString())).thenReturn("01310100", "04547130");
        when(cepUtils.existeNaBase(anyString())).thenReturn(true);
        when(freteMapper.toMelhorEnvioRequest(any(EnvioRequestDTO.class))).thenReturn(mockRequest);
        when(melhorEnvioClient.calcularFrete(any(MelhorEnvioRequest.class))).thenReturn(listaVazia);
        when(freteMapper.toFreteResponseDTO(any(EnvioRequestDTO.class), anyList())).thenReturn(responseVazio);

        FreteResponseDTO resultado = freteService.calcularFrete(requestDTO);

        assertNotNull(resultado);
        assertEquals("Nenhum serviço disponível", resultado.getMensagem());
    }
}
