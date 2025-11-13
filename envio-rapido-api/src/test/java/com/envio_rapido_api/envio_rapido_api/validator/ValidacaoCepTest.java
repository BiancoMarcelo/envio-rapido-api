package com.envio_rapido_api.envio_rapido_api.validator;

import com.envio_rapido_api.envio_rapido_api.exception.RequisicaoInvalidaException;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

@DisplayName("Testes do ValidacaoCep")
class ValidacaoCepTest {

    private ValidacaoCep validacaoCep;

    @BeforeEach
    void setUp() {
        validacaoCep = new ValidacaoCep();
    }

    @Test
    @DisplayName("Deve validar CEP válido com hífen")
    void deveValidarCepValidoComHifen() {

        String cep = "01310-100";

        boolean resultado = validacaoCep.eValido(cep);

        assertTrue(resultado);
    }

    @Test
    @DisplayName("Deve validar CEP válido sem hífen")
    void deveValidarCepValidoSemHifen() {

        String cep = "01310100";

        boolean resultado = validacaoCep.eValido(cep);

        assertTrue(resultado);
    }

    @Test
    @DisplayName("Deve invalidar CEP com menos de 8 dígitos")
    void deveInvalidarCepComMenosDe8Digitos() {

        String cep = "0131010";

        boolean resultado = validacaoCep.eValido(cep);

        assertFalse(resultado);
    }

    @Test
    @DisplayName("Deve invalidar CEP com mais de 8 dígitos")
    void deveInvalidarCepComMaisDe8Digitos() {

        String cep = "013101001";

        boolean resultado = validacaoCep.eValido(cep);

        assertFalse(resultado);
    }

    @Test
    @DisplayName("Deve invalidar CEP nulo")
    void deveInvalidarCepNulo() {

        String cep = null;

        boolean resultado = validacaoCep.eValido(cep);

        assertFalse(resultado);
    }

    @Test
    @DisplayName("Deve invalidar CEP vazio")
    void deveInvalidarCepVazio() {

        String cep = "";

        boolean resultado = validacaoCep.eValido(cep);

        assertFalse(resultado);
    }

    @Test
    @DisplayName("Deve invalidar CEP apenas com espaços")
    void deveInvalidarCepApenasComEspacos() {

        String cep = "   ";

        boolean resultado = validacaoCep.eValido(cep);

        assertFalse(resultado);
    }

    @Test
    @DisplayName("Deve limpar caracteres especiais do CEP")
    void deveLimparCaracteresEspeciaisDoCep() {

        String cep = "01.310-100";

        String resultado = validacaoCep.limpar(cep);

        assertEquals("01310100", resultado);
    }

    @Test
    @DisplayName("Deve retornar string vazia ao limpar CEP nulo")
    void deveRetornarStringVaziaAoLimparCepNulo() {

        String cep = null;

        String resultado = validacaoCep.limpar(cep);

        assertEquals("", resultado);
    }

    @Test
    @DisplayName("Deve limpar CEP mantendo apenas números")
    void deveLimparCepMantendoApenasNumeros() {

        String cep = "ABC01310-100XYZ";

        String resultado = validacaoCep.limpar(cep);

        assertEquals("01310100", resultado);
    }

    @Test
    @DisplayName("Deve lançar exceção ao validar CEP inválido")
    void deveLancarExcecaoAoValidarCepInvalido() {

        String cep = "12345";

        RequisicaoInvalidaException exception = assertThrows(
                RequisicaoInvalidaException.class,
                () -> validacaoCep.validarOuLancarExcecao(cep, "CEP")
        );

        assertEquals("CEP inválido", exception.getMessage());
    }

    @Test
    @DisplayName("Não deve lançar exceção ao validar CEP válido")
    void naoDeveLancarExcecaoAoValidarCepValido() {

        String cep = "01310-100";

        assertDoesNotThrow(() -> validacaoCep.validarOuLancarExcecao(cep, "CEP"));
    }

    @Test
    @DisplayName("Deve validar CEP com espaços que será limpo")
    void deveValidarCepComEspacosQueSeraLimpo() {

        String cep = "01310 100";

        boolean resultado = validacaoCep.eValido(cep);

        assertTrue(resultado);
    }

    @Test
    @DisplayName("Deve invalidar CEP com letras")
    void deveInvalidarCepComLetras() {

        String cep = "ABC12345";

        boolean resultado = validacaoCep.eValido(cep);

        assertFalse(resultado);
    }
}
