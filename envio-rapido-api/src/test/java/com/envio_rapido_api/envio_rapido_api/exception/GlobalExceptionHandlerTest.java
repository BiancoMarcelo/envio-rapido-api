package com.envio_rapido_api.envio_rapido_api.exception;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.BindingResult;
import org.springframework.validation.FieldError;
import org.springframework.web.HttpRequestMethodNotSupportedException;
import org.springframework.web.bind.MethodArgumentNotValidException;

import java.util.List;
import java.util.Map;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.when;

@ExtendWith(MockitoExtension.class)
@DisplayName("Testes do GlobalExceptionHandler")
class GlobalExceptionHandlerTest {

    @InjectMocks
    private GlobalExceptionHandler exceptionHandler;

    @Mock
    private BindingResult bindingResult;

    @Test
    @DisplayName("Deve tratar RecursoNaoEncontradoException corretamente")
    void deveTratarRecursoNaoEncontradoException() {

        String mensagem = "Recurso com ID 1 não encontrado";
        RecursoNaoEncontradoException exception = new RecursoNaoEncontradoException(mensagem);

        ResponseEntity<Map<String, Object>> response = exceptionHandler.handleNotFound(exception);

        assertNotNull(response);
        assertEquals(HttpStatus.NOT_FOUND, response.getStatusCode());

        Map<String, Object> body = response.getBody();
        assertNotNull(body);
        assertEquals(HttpStatus.NOT_FOUND.value(), body.get("status"));
        assertEquals("Recurso não encontrado", body.get("erro"));
        assertEquals(mensagem, body.get("mensagem"));
        assertTrue(body.containsKey("timestamp"));
    }

    @Test
    @DisplayName("Deve tratar RequisicaoInvalidaException corretamente")
    void deveTratarRequisicaoInvalidaException() {

        String mensagem = "Dados inválidos fornecidos";
        RequisicaoInvalidaException exception = new RequisicaoInvalidaException(mensagem);

        ResponseEntity<Map<String, Object>> response = exceptionHandler.handleBadRequest(exception);

        assertNotNull(response);
        assertEquals(HttpStatus.BAD_REQUEST, response.getStatusCode());

        Map<String, Object> body = response.getBody();
        assertNotNull(body);
        assertEquals(HttpStatus.BAD_REQUEST.value(), body.get("status"));
        assertEquals("Requisição inválida", body.get("erro"));
        assertEquals(mensagem, body.get("mensagem"));
        assertTrue(body.containsKey("timestamp"));
    }

    @Test
    @DisplayName("Deve tratar Exception genérica corretamente")
    void deveTratarExceptionGenerica() {

        String mensagem = "Erro inesperado";
        Exception exception = new Exception(mensagem);

        ResponseEntity<Map<String, Object>> response = exceptionHandler.handleGeneric(exception);

        assertNotNull(response);
        assertEquals(HttpStatus.INTERNAL_SERVER_ERROR, response.getStatusCode());

        Map<String, Object> body = response.getBody();
        assertNotNull(body);
        assertEquals(HttpStatus.INTERNAL_SERVER_ERROR.value(), body.get("status"));
        assertEquals("Erro interno no servidor", body.get("erro"));
        assertEquals(mensagem, body.get("mensagem"));
        assertTrue(body.containsKey("timestamp"));
    }

    @Test
    @DisplayName("Deve tratar MethodArgumentNotValidException corretamente")
    void deveTratarMethodArgumentNotValidException() {

        FieldError fieldError1 = new FieldError("objeto", "campo1", "não pode ser vazio");
        FieldError fieldError2 = new FieldError("objeto", "campo2", "deve ser um email válido");

        when(bindingResult.getFieldErrors()).thenReturn(List.of(fieldError1, fieldError2));

        MethodArgumentNotValidException exception = new MethodArgumentNotValidException(null, bindingResult);

        ResponseEntity<Map<String, Object>> response = exceptionHandler.handleValidationErrors(exception);

        assertNotNull(response);
        assertEquals(HttpStatus.BAD_REQUEST, response.getStatusCode());

        Map<String, Object> body = response.getBody();
        assertNotNull(body);
        assertEquals(HttpStatus.BAD_REQUEST.value(), body.get("status"));
        assertEquals("Erro de validação", body.get("erro"));
        assertTrue(body.containsKey("mensagens"));

        @SuppressWarnings("unchecked")
        List<String> mensagens = (List<String>) body.get("mensagens");
        assertEquals(2, mensagens.size());
        assertTrue(mensagens.contains("campo1: não pode ser vazio"));
        assertTrue(mensagens.contains("campo2: deve ser um email válido"));
    }

    @Test
    @DisplayName("Deve tratar HttpRequestMethodNotSupportedException corretamente")
    void deveTratarHttpRequestMethodNotSupportedException() {

        HttpRequestMethodNotSupportedException exception =
                new HttpRequestMethodNotSupportedException("DELETE");

        ResponseEntity<Map<String, Object>> response = exceptionHandler.handleMethodNotSupported(exception);

        assertNotNull(response);
        assertEquals(HttpStatus.METHOD_NOT_ALLOWED, response.getStatusCode());

        Map<String, Object> body = response.getBody();
        assertNotNull(body);
        assertEquals(HttpStatus.METHOD_NOT_ALLOWED.value(), body.get("status"));
        assertEquals("Método não permitido", body.get("erro"));
        assertTrue(body.get("mensagem").toString().contains("DELETE"));
        assertTrue(body.containsKey("timestamp"));
    }
}
