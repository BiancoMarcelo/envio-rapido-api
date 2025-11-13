package com.envio_rapido_api.envio_rapido_api.model;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

@DisplayName("Testes do modelo Envio")
class EnvioTest {

    private Envio envio;
    private Usuario usuario;

    @BeforeEach
    void setUp() {
        envio = new Envio();
        usuario = new Usuario();
        usuario.setId(1L);
        usuario.setNomeUsuario("Marcelo Bianco");
    }

    @Test
    @DisplayName("Deve criar envio com construtor padrão")
    void deveCriarEnvioComConstrutorPadrao() {

        Envio novoEnvio = new Envio();

        assertNotNull(novoEnvio);
        assertNull(novoEnvio.getId());
        assertNull(novoEnvio.getNomeRemetente());
    }

    @Test
    @DisplayName("Deve definir e obter ID corretamente")
    void deveDefinirEObterIdCorretamente() {

        Long id = 1L;

        envio.setId(id);

        assertEquals(id, envio.getId());
    }

    @Test
    @DisplayName("Deve definir e obter nome do remetente")
    void deveDefinirEObterNomeRemetente() {

        String nome = "Maria Santos";

        envio.setNomeRemetente(nome);

        assertEquals(nome, envio.getNomeRemetente());
    }

    @Test
    @DisplayName("Deve definir e obter endereço")
    void deveDefinirEObterEndereco() {

        String endereco = "Rua Teste, 123";

        envio.setEndereco(endereco);

        assertEquals(endereco, envio.getEndereco());
    }

    @Test
    @DisplayName("Deve definir e obter CEP de origem")
    void deveDefinirEObterCepOrigem() {

        String cep = "01310-100";

        envio.setCepOrigem(cep);

        assertEquals(cep, envio.getCepOrigem());
    }

    @Test
    @DisplayName("Deve definir e obter CEP de destino")
    void deveDefinirEObterCepDestino() {

        String cep = "04547-130";

        envio.setCepDestino(cep);

        assertEquals(cep, envio.getCepDestino());
    }

    @Test
    @DisplayName("Deve definir e obter largura da caixa")
    void deveDefinirEObterLarguraCaixa() {

        double largura = 10.5;

        envio.setLarguraCaixa(largura);

        assertEquals(largura, envio.getLarguraCaixa());
    }

    @Test
    @DisplayName("Deve definir e obter altura da caixa")
    void deveDefinirEObterAlturaCaixa() {

        double altura = 15.0;

        envio.setAlturaCaixa(altura);

        assertEquals(altura, envio.getAlturaCaixa());
    }

    @Test
    @DisplayName("Deve definir e obter comprimento da caixa")
    void deveDefinirEObterComprimentoCaixa() {

        double comprimento = 20.5;

        envio.setComprimentoCaixa(comprimento);

        assertEquals(comprimento, envio.getComprimentoCaixa());
    }

    @Test
    @DisplayName("Deve definir e obter valor PAC")
    void deveDefinirEObterValorPAC() {

        Double valor = 25.50;

        envio.setValorPAC(valor);

        assertEquals(valor, envio.getValorPAC());
    }

    @Test
    @DisplayName("Deve definir e obter prazo PAC")
    void deveDefinirEObterPrazoPAC() {

        Integer prazo = 5;

        envio.setPrazoPAC(prazo);

        assertEquals(prazo, envio.getPrazoPAC());
    }

    @Test
    @DisplayName("Deve definir e obter valor SEDEX")
    void deveDefinirEObterValorSEDEX() {

        Double valor = 45.80;

        envio.setValorSEDEX(valor);

        assertEquals(valor, envio.getValorSEDEX());
    }

    @Test
    @DisplayName("Deve definir e obter prazo SEDEX")
    void deveDefinirEObterPrazoSEDEX() {

        Integer prazo = 2;

        envio.setPrazoSEDEX(prazo);

        assertEquals(prazo, envio.getPrazoSEDEX());
    }

    @Test
    @DisplayName("Deve definir e obter usuário")
    void deveDefinirEObterUsuario() {

        envio.setUsuario(usuario);

        assertNotNull(envio.getUsuario());
        assertEquals(usuario, envio.getUsuario());
        assertEquals(1L, envio.getUsuario().getId());
    }

    @Test
    @DisplayName("Deve permitir valores nulos para campos opcionais")
    void devePermitirValoresNulosParaCamposOpcionais() {

        envio.setValorPAC(null);
        envio.setPrazoPAC(null);
        envio.setValorSEDEX(null);
        envio.setPrazoSEDEX(null);

        assertNull(envio.getValorPAC());
        assertNull(envio.getPrazoPAC());
        assertNull(envio.getValorSEDEX());
        assertNull(envio.getPrazoSEDEX());
    }

    @Test
    @DisplayName("Deve criar envio completo com todos os dados")
    void deveCriarEnvioCompletoComTodosOsDados() {

        envio.setId(1L);
        envio.setNomeRemetente("João Silva");
        envio.setEndereco("Rua Teste, 123");
        envio.setCepOrigem("01310-100");
        envio.setCepDestino("04547-130");
        envio.setLarguraCaixa(10.0);
        envio.setAlturaCaixa(15.0);
        envio.setComprimentoCaixa(20.0);
        envio.setValorPAC(25.50);
        envio.setPrazoPAC(5);
        envio.setValorSEDEX(45.80);
        envio.setPrazoSEDEX(2);
        envio.setUsuario(usuario);

        assertNotNull(envio);
        assertEquals(1L, envio.getId());
        assertEquals("João Silva", envio.getNomeRemetente());
        assertEquals("Rua Teste, 123", envio.getEndereco());
        assertEquals("01310-100", envio.getCepOrigem());
        assertEquals("04547-130", envio.getCepDestino());
        assertEquals(10.0, envio.getLarguraCaixa());
        assertEquals(15.0, envio.getAlturaCaixa());
        assertEquals(20.0, envio.getComprimentoCaixa());
        assertEquals(25.50, envio.getValorPAC());
        assertEquals(5, envio.getPrazoPAC());
        assertEquals(45.80, envio.getValorSEDEX());
        assertEquals(2, envio.getPrazoSEDEX());
        assertNotNull(envio.getUsuario());
    }
}
