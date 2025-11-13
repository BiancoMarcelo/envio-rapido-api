package com.envio_rapido_api.envio_rapido_api.mapper;

import com.envio_rapido_api.envio_rapido_api.client.MelhorEnvioResponse;
import com.envio_rapido_api.envio_rapido_api.dto.EnvioRequestDTO;
import com.envio_rapido_api.envio_rapido_api.dto.FreteResponseDTO;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.ArrayList;
import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

@DisplayName("Testes do FreteMapper")
class FreteMapperTest {

    private FreteMapper freteMapper;
    private EnvioRequestDTO requestDTO;

    @BeforeEach
    void setUp() {
        freteMapper = new FreteMapper();

        requestDTO = new EnvioRequestDTO();
        requestDTO.setNomeRemetente("João Silva");
        requestDTO.setCepOrigem("01310-100");
        requestDTO.setCepDestino("04547-130");
        requestDTO.setLarguraCaixa(10.0);
        requestDTO.setAlturaCaixa(15.0);
        requestDTO.setComprimentoCaixa(20.0);
    }

    @Test
    @DisplayName("Deve mapear MelhorEnvioResponse para FreteResponseDTO com sucesso")
    void deveMapeParFreteResponseDTOComSucesso() {

        MelhorEnvioResponse respostaPAC = new MelhorEnvioResponse();
        respostaPAC.setId(1L);
        respostaPAC.setName("PAC");
        respostaPAC.setPrice("25.50");
        respostaPAC.setDelivery_time(5);

        MelhorEnvioResponse respostaSEDEX = new MelhorEnvioResponse();
        respostaSEDEX.setId(2L);
        respostaSEDEX.setName("SEDEX");
        respostaSEDEX.setPrice("45.80");
        respostaSEDEX.setDelivery_time(2);

        List<MelhorEnvioResponse> respostas = List.of(respostaPAC, respostaSEDEX);

        FreteResponseDTO resultado = freteMapper.toFreteResponseDTO(requestDTO, respostas);

        assertNotNull(resultado);
        assertEquals("Cálculo de frete realizado com sucesso.", resultado.getMensagem());
        assertEquals("João Silva", resultado.getNomeRemetente());
        assertEquals("01310-100", resultado.getCepOrigem());
        assertEquals("04547-130", resultado.getCepDestino());

        assertNotNull(resultado.getFrete());
        assertEquals(25.50, resultado.getFrete().getValorPAC());
        assertEquals(5, resultado.getFrete().getPrazoPAC());
        assertEquals(45.80, resultado.getFrete().getValorSEDEX());
        assertEquals(2, resultado.getFrete().getPrazoSEDEX());
    }

    @Test
    @DisplayName("Deve mapear apenas PAC quando SEDEX não está disponível")
    void deveMapeApensPACQuandoSEDEXNaoDisponivel() {
        // Arrange
        MelhorEnvioResponse respostaPAC = new MelhorEnvioResponse();
        respostaPAC.setId(1L);
        respostaPAC.setName("PAC");
        respostaPAC.setPrice("25.50");
        respostaPAC.setDelivery_time(5);

        List<MelhorEnvioResponse> respostas = List.of(respostaPAC);

        FreteResponseDTO resultado = freteMapper.toFreteResponseDTO(requestDTO, respostas);

        assertNotNull(resultado);
        assertEquals("Cálculo de frete realizado com sucesso.", resultado.getMensagem());
        assertNotNull(resultado.getFrete());
        assertEquals(25.50, resultado.getFrete().getValorPAC());
        assertEquals(5, resultado.getFrete().getPrazoPAC());
        assertNull(resultado.getFrete().getValorSEDEX());
        assertNull(resultado.getFrete().getPrazoSEDEX());
    }

    @Test
    @DisplayName("Deve mapear apenas SEDEX quando PAC não está disponível")
    void deveMapeApenasSEDEXQuandoPACNaoDisponivel() {

        MelhorEnvioResponse respostaSEDEX = new MelhorEnvioResponse();
        respostaSEDEX.setId(2L);
        respostaSEDEX.setName("SEDEX");
        respostaSEDEX.setPrice("45.80");
        respostaSEDEX.setDelivery_time(2);

        List<MelhorEnvioResponse> respostas = List.of(respostaSEDEX);

        FreteResponseDTO resultado = freteMapper.toFreteResponseDTO(requestDTO, respostas);

        assertNotNull(resultado);
        assertEquals("Cálculo de frete realizado com sucesso.", resultado.getMensagem());
        assertNotNull(resultado.getFrete());
        assertNull(resultado.getFrete().getValorPAC());
        assertNull(resultado.getFrete().getPrazoPAC());
        assertEquals(45.80, resultado.getFrete().getValorSEDEX());
        assertEquals(2, resultado.getFrete().getPrazoSEDEX());
    }

    @Test
    @DisplayName("Deve retornar mensagem de nenhum serviço disponível quando lista vazia")
    void deveRetornarMensagemNenhumServicoDisponivelQuandoListaVazia() {

        List<MelhorEnvioResponse> respostas = new ArrayList<>();

        FreteResponseDTO resultado = freteMapper.toFreteResponseDTO(requestDTO, respostas);

        assertNotNull(resultado);
        assertEquals("Nenhum serviço de frete disponível para este trecho.", resultado.getMensagem());
        assertNotNull(resultado.getFrete());
        assertNull(resultado.getFrete().getValorPAC());
        assertNull(resultado.getFrete().getPrazoSEDEX());
    }

    @Test
    @DisplayName("Deve tratar erro no PAC corretamente")
    void deveTratarErroNoPACCorretamente() {

        MelhorEnvioResponse respostaPAC = new MelhorEnvioResponse();
        respostaPAC.setId(1L);
        respostaPAC.setName("PAC");
        respostaPAC.setError("CEP de destino não atendido");

        List<MelhorEnvioResponse> respostas = List.of(respostaPAC);

        FreteResponseDTO resultado = freteMapper.toFreteResponseDTO(requestDTO, respostas);

        assertNotNull(resultado);
        assertEquals("Nenhum serviço de frete disponível para este trecho.", resultado.getMensagem());
        assertEquals("CEP de destino não atendido", resultado.getFrete().getValorPAC());
        assertEquals("CEP de destino não atendido", resultado.getFrete().getPrazoPAC());
    }

    @Test
    @DisplayName("Deve tratar erro no SEDEX corretamente")
    void deveTratarErroNoSEDEXCorretamente() {

        MelhorEnvioResponse respostaSEDEX = new MelhorEnvioResponse();
        respostaSEDEX.setId(2L);
        respostaSEDEX.setName("SEDEX");
        respostaSEDEX.setError("Serviço indisponível para este trecho");

        List<MelhorEnvioResponse> respostas = List.of(respostaSEDEX);

        FreteResponseDTO resultado = freteMapper.toFreteResponseDTO(requestDTO, respostas);

        assertNotNull(resultado);
        assertEquals("Nenhum serviço de frete disponível para este trecho.", resultado.getMensagem());
        assertEquals("Serviço indisponível para este trecho", resultado.getFrete().getValorSEDEX());
        assertEquals("Serviço indisponível para este trecho", resultado.getFrete().getPrazoSEDEX());
    }

    @Test
    @DisplayName("Deve tratar PAC com sucesso e SEDEX com erro")
    void deveTratarPACComSucessoESEDEXComErro() {

        MelhorEnvioResponse respostaPAC = new MelhorEnvioResponse();
        respostaPAC.setId(1L);
        respostaPAC.setPrice("25.50");
        respostaPAC.setDelivery_time(5);

        MelhorEnvioResponse respostaSEDEX = new MelhorEnvioResponse();
        respostaSEDEX.setId(2L);
        respostaSEDEX.setError("Serviço indisponível");

        List<MelhorEnvioResponse> respostas = List.of(respostaPAC, respostaSEDEX);

        FreteResponseDTO resultado = freteMapper.toFreteResponseDTO(requestDTO, respostas);

        assertNotNull(resultado);
        assertEquals("Cálculo de frete realizado com sucesso.", resultado.getMensagem());
        assertEquals(25.50, resultado.getFrete().getValorPAC());
        assertEquals(5, resultado.getFrete().getPrazoPAC());
        assertEquals("Serviço indisponível", resultado.getFrete().getValorSEDEX());
        assertEquals("Serviço indisponível", resultado.getFrete().getPrazoSEDEX());
    }

    @Test
    @DisplayName("Deve ignorar serviços com IDs diferentes de 1 e 2")
    void deveIgnorarServicosComIDsDiferentes() {

        MelhorEnvioResponse respostaPAC = new MelhorEnvioResponse();
        respostaPAC.setId(1L);
        respostaPAC.setPrice("25.50");
        respostaPAC.setDelivery_time(5);

        MelhorEnvioResponse respostaOutro = new MelhorEnvioResponse();
        respostaOutro.setId(3L); // ID diferente (ex: Jadlog)
        respostaOutro.setPrice("60.00");
        respostaOutro.setDelivery_time(3);

        List<MelhorEnvioResponse> respostas = List.of(respostaPAC, respostaOutro);

        FreteResponseDTO resultado = freteMapper.toFreteResponseDTO(requestDTO, respostas);

        assertNotNull(resultado);
        assertEquals(25.50, resultado.getFrete().getValorPAC());
        assertNull(resultado.getFrete().getValorSEDEX()); // Deve ser null pois ID 3 foi ignorado
    }

    @Test
    @DisplayName("Deve converter string de preço corretamente")
    void deveConverterStringDePrecoCorretamente() {

        MelhorEnvioResponse resposta = new MelhorEnvioResponse();
        resposta.setId(1L);
        resposta.setPrice("100.99");
        resposta.setDelivery_time(7);

        List<MelhorEnvioResponse> respostas = List.of(resposta);

        FreteResponseDTO resultado = freteMapper.toFreteResponseDTO(requestDTO, respostas);

        assertNotNull(resultado);
        assertEquals(100.99, resultado.getFrete().getValorPAC());
    }

    @Test
    @DisplayName("Deve tratar price null sem erro")
    void deveTratarPriceNullSemErro() {

        MelhorEnvioResponse resposta = new MelhorEnvioResponse();
        resposta.setId(1L);
        resposta.setPrice(null);
        resposta.setDelivery_time(5);

        List<MelhorEnvioResponse> respostas = List.of(resposta);

        FreteResponseDTO resultado = freteMapper.toFreteResponseDTO(requestDTO, respostas);

        assertNotNull(resultado);
        assertNull(resultado.getFrete().getValorPAC());
        assertEquals(5, resultado.getFrete().getPrazoPAC());
    }
}
