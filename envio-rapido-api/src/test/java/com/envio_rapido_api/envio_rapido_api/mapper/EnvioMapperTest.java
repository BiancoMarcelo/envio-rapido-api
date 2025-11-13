package com.envio_rapido_api.envio_rapido_api.mapper;

import com.envio_rapido_api.envio_rapido_api.dto.EnvioRequestDTO;
import com.envio_rapido_api.envio_rapido_api.dto.EnvioResponseDTO;
import com.envio_rapido_api.envio_rapido_api.model.Envio;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

@DisplayName("Testes do EnvioMapper")
class EnvioMapperTest {

    private EnvioMapper envioMapper;
    private EnvioRequestDTO requestDTO;
    private Envio envio;

    @BeforeEach
    void setUp() {
        envioMapper = new EnvioMapper();

        requestDTO = new EnvioRequestDTO();
        requestDTO.setNomeRemetente("João Silva");
        requestDTO.setEndereco("Rua Teste, 123");
        requestDTO.setCepOrigem("01310-100");
        requestDTO.setCepDestino("04547-130");
        requestDTO.setLarguraCaixa(10.0);
        requestDTO.setAlturaCaixa(15.0);
        requestDTO.setComprimentoCaixa(20.0);

        envio = new Envio();
        envio.setId(1L);
        envio.setNomeRemetente("Maria Santos");
        envio.setEndereco("Av. Teste, 456");
        envio.setCepOrigem("01310-100");
        envio.setCepDestino("04547-130");
        envio.setLarguraCaixa(10.0);
        envio.setAlturaCaixa(15.0);
        envio.setComprimentoCaixa(20.0);
        envio.setValorPAC(25.50);
        envio.setPrazoPAC(5);
        envio.setValorSEDEX(45.80);
        envio.setPrazoSEDEX(2);
    }

    @Test
    @DisplayName("Deve converter EnvioRequestDTO para Envio")
    void deveConverterRequestDTOParaEntity() {

        Envio resultado = envioMapper.toEntity(requestDTO);

        assertNotNull(resultado);
        assertEquals(requestDTO.getNomeRemetente(), resultado.getNomeRemetente());
        assertEquals(requestDTO.getEndereco(), resultado.getEndereco());
        assertEquals(requestDTO.getCepOrigem(), resultado.getCepOrigem());
        assertEquals(requestDTO.getCepDestino(), resultado.getCepDestino());
        assertEquals(requestDTO.getLarguraCaixa(), resultado.getLarguraCaixa());
        assertEquals(requestDTO.getAlturaCaixa(), resultado.getAlturaCaixa());
        assertEquals(requestDTO.getComprimentoCaixa(), resultado.getComprimentoCaixa());
    }

    @Test
    @DisplayName("Deve converter Envio para EnvioResponseDTO")
    void deveConverterEntityParaResponseDTO() {

        EnvioResponseDTO resultado = envioMapper.toResponseDTO(envio);

        assertNotNull(resultado);
        assertEquals(envio.getId(), resultado.getId());
        assertEquals(envio.getNomeRemetente(), resultado.getNomeRemetente());
        assertEquals(envio.getCepOrigem(), resultado.getCepOrigem());
        assertEquals(envio.getCepDestino(), resultado.getCepDestino());
        assertEquals(envio.getLarguraCaixa(), resultado.getLarguraCaixa());
        assertEquals(envio.getAlturaCaixa(), resultado.getAlturaCaixa());
        assertEquals(envio.getComprimentoCaixa(), resultado.getComprimentoCaixa());

        assertNotNull(resultado.getFrete());
        assertEquals(envio.getValorPAC(), resultado.getFrete().getValorPAC());
        assertEquals(envio.getPrazoPAC(), resultado.getFrete().getPrazoPAC());
        assertEquals(envio.getValorSEDEX(), resultado.getFrete().getValorSEDEX());
        assertEquals(envio.getPrazoSEDEX(), resultado.getFrete().getPrazoSEDEX());
    }

    @Test
    @DisplayName("Deve atualizar entidade a partir do DTO")
    void deveAtualizarEntityAPartirDoDTO() {

        Envio envioExistente = new Envio();
        envioExistente.setId(1L);
        envioExistente.setNomeRemetente("Nome Antigo");

        envioMapper.updateEntityFromDTO(requestDTO, envioExistente);

        assertEquals(1L, envioExistente.getId()); // ID não deve mudar
        assertEquals(requestDTO.getNomeRemetente(), envioExistente.getNomeRemetente());
        assertEquals(requestDTO.getEndereco(), envioExistente.getEndereco());
        assertEquals(requestDTO.getCepOrigem(), envioExistente.getCepOrigem());
        assertEquals(requestDTO.getCepDestino(), envioExistente.getCepDestino());
        assertEquals(requestDTO.getLarguraCaixa(), envioExistente.getLarguraCaixa());
        assertEquals(requestDTO.getAlturaCaixa(), envioExistente.getAlturaCaixa());
        assertEquals(requestDTO.getComprimentoCaixa(), envioExistente.getComprimentoCaixa());
    }

    @Test
    @DisplayName("Deve mapear corretamente valores nulos")
    void deveMapeCorretamenteValoresNulos() {

        EnvioRequestDTO dtoComNulos = new EnvioRequestDTO();

        Envio resultado = envioMapper.toEntity(dtoComNulos);

        assertNotNull(resultado);
        assertNull(resultado.getNomeRemetente());
        assertNull(resultado.getEndereco());
        assertNull(resultado.getCepOrigem());
        assertNull(resultado.getCepDestino());
        assertNull(resultado.getLarguraCaixa());
        assertNull(resultado.getAlturaCaixa());
        assertNull(resultado.getComprimentoCaixa());
    }

    @Test
    @DisplayName("Deve criar novo objeto FreteInfo no ResponseDTO")
    void deveCriarNovoObjetoFreteInfoNoResponseDTO() {

        EnvioResponseDTO resultado = envioMapper.toResponseDTO(envio);

        assertNotNull(resultado.getFrete());
        assertInstanceOf(com.envio_rapido_api.envio_rapido_api.dto.FreteResponseDTO.FreteInfo.class,
                resultado.getFrete());
    }
}
