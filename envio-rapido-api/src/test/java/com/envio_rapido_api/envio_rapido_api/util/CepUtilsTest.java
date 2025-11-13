package com.envio_rapido_api.envio_rapido_api.util;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import org.springframework.web.client.RestTemplate;

import java.util.HashMap;
import java.util.Map;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.ArgumentMatchers.anyString;
import static org.mockito.ArgumentMatchers.eq;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
@DisplayName("Testes do CepUtils")
class CepUtilsTest {

    @Mock
    private RestTemplate restTemplate;

    @InjectMocks
    private CepUtils cepUtils;

    @Test
    @DisplayName("Deve retornar true quando CEP existe na base ViaCEP")
    void deveRetornarTrueQuandoCepExiste() {

        String cep = "01310-100";
        Map<String, Object> response = new HashMap<>();
        response.put("cep", "01310-100");
        response.put("logradouro", "Avenida Paulista");

        when(restTemplate.getForObject(anyString(), eq(Map.class))).thenReturn(response);

        boolean resultado = cepUtils.existeNaBase(cep);

        assertTrue(resultado);
        verify(restTemplate, times(1)).getForObject(anyString(), eq(Map.class));
    }

    @Test
    @DisplayName("Deve retornar false quando CEP não existe na base ViaCEP")
    void deveRetornarFalseQuandoCepNaoExiste() {

        String cep = "99999-999";
        Map<String, Object> response = new HashMap<>();
        response.put("erro", true);

        when(restTemplate.getForObject(anyString(), eq(Map.class))).thenReturn(response);

        boolean resultado = cepUtils.existeNaBase(cep);

        assertFalse(resultado);
    }

    @Test
    @DisplayName("Deve retornar false quando ocorre exception")
    void deveRetornarFalseQuandoOcorreException() {

        String cep = "01310-100";
        when(restTemplate.getForObject(anyString(), eq(Map.class)))
                .thenThrow(new RuntimeException("Erro de conexão"));

        boolean resultado = cepUtils.existeNaBase(cep);

        assertFalse(resultado);
    }

    @Test
    @DisplayName("Deve remover caracteres não numéricos do CEP")
    void deveRemoverCaracteresNaoNumericosDoCep() {

        String cep = "01310-100";
        Map<String, Object> response = new HashMap<>();
        response.put("cep", "01310-100");

        when(restTemplate.getForObject(contains("01310100"), eq(Map.class))).thenReturn(response);

        boolean resultado = cepUtils.existeNaBase(cep);

        assertTrue(resultado);
        verify(restTemplate).getForObject(contains("01310100"), eq(Map.class));
    }

    @Test
    @DisplayName("Deve retornar false quando resposta é null")
    void deveRetornarFalseQuandoRespostaNula() {

        String cep = "01310-100";
        when(restTemplate.getForObject(anyString(), eq(Map.class))).thenReturn(null);

        boolean resultado = cepUtils.existeNaBase(cep);

        assertFalse(resultado);
    }
}