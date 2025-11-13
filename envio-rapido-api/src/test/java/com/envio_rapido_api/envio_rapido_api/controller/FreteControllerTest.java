package com.envio_rapido_api.envio_rapido_api.controller;

import com.envio_rapido_api.envio_rapido_api.dto.EnvioRequestDTO;
import com.envio_rapido_api.envio_rapido_api.dto.FreteResponseDTO;
import com.envio_rapido_api.envio_rapido_api.service.EnvioService;
import com.envio_rapido_api.envio_rapido_api.service.FreteService;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
@DisplayName("Testes do FreteController")
class FreteControllerTest {

    @Mock
    private EnvioService envioService;

    @Mock
    private FreteService freteService;

    @InjectMocks
    private FreteController freteController;

    private EnvioRequestDTO requestDTO;
    private FreteResponseDTO responseDTO;

    @BeforeEach
    void setUp() {
        requestDTO = new EnvioRequestDTO();
        requestDTO.setNomeRemetente("João Silva");
        requestDTO.setEndereco("Rua Teste, 123");
        requestDTO.setCepOrigem("01310-100");
        requestDTO.setCepDestino("04547-130");
        requestDTO.setLarguraCaixa(10.0);
        requestDTO.setAlturaCaixa(10.0);
        requestDTO.setComprimentoCaixa(10.0);

        responseDTO = new FreteResponseDTO();
        responseDTO.setMensagem("Cálculo realizado com sucesso");
    }

    @Test
    @DisplayName("Deve calcular frete com sucesso")
    void deveCalcularFreteComSucesso() {

        when(freteService.calcularFrete(any(EnvioRequestDTO.class))).thenReturn(responseDTO);

        ResponseEntity<?> response = freteController.calcularFrete(requestDTO);

        assertNotNull(response);
        assertEquals(HttpStatus.OK, response.getStatusCode());
        assertEquals(responseDTO, response.getBody());
        verify(freteService, times(1)).calcularFrete(any(EnvioRequestDTO.class));
    }

    @Test
    @DisplayName("Deve retornar bad request quando CEP for inválido")
    void deveRetornarBadRequestQuandoCepInvalido() {

        responseDTO.setMensagem("CEP inválido.");
        when(freteService.calcularFrete(any(EnvioRequestDTO.class))).thenReturn(responseDTO);

        ResponseEntity<?> response = freteController.calcularFrete(requestDTO);

        assertNotNull(response);
        assertEquals(HttpStatus.BAD_REQUEST, response.getStatusCode());
        assertEquals(responseDTO, response.getBody());
    }

    @Test
    @DisplayName("Deve retornar erro interno quando ocorrer exceção")
    void deveRetornarErroInternoQuandoOcorrerExcecao() {

        when(freteService.calcularFrete(any(EnvioRequestDTO.class)))
                .thenThrow(new RuntimeException("Erro no serviço"));

        ResponseEntity<?> response = freteController.calcularFrete(requestDTO);

        assertNotNull(response);
        assertEquals(HttpStatus.INTERNAL_SERVER_ERROR, response.getStatusCode());
    }
}
