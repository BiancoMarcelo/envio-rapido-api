package com.envio_rapido_api.envio_rapido_api.mapper;

import com.envio_rapido_api.envio_rapido_api.dto.EnvioRequestDTO;
import com.envio_rapido_api.envio_rapido_api.dto.EnvioResponseDTO;
import com.envio_rapido_api.envio_rapido_api.dto.FreteResponseDTO;
import com.envio_rapido_api.envio_rapido_api.model.Envio;
import org.springframework.stereotype.Component;

@Component
public class EnvioMapper {

    public Envio toEntity(EnvioRequestDTO dto) {
        Envio envio = new Envio();
        envio.setNomeRemetente(dto.getNomeRemetente());
        envio.setEndereco(dto.getEndereco());
        envio.setCepOrigem(dto.getCepOrigem());
        envio.setCepDestino(dto.getCepDestino());
        envio.setLarguraCaixa(dto.getLarguraCaixa());
        envio.setAlturaCaixa(dto.getAlturaCaixa());
        envio.setComprimentoCaixa(dto.getComprimentoCaixa());
        return envio;
    }

    public EnvioResponseDTO toResponseDTO(Envio envio) {
        EnvioResponseDTO dto = new EnvioResponseDTO();
        dto.setId(envio.getId());
        dto.setNomeRemetente(envio.getNomeRemetente());
        dto.setCepOrigem(envio.getCepOrigem());
        dto.setCepDestino(envio.getCepDestino());
        dto.setLarguraCaixa(envio.getLarguraCaixa());
        dto.setAlturaCaixa(envio.getAlturaCaixa());
        dto.setComprimentoCaixa(envio.getComprimentoCaixa());

        FreteResponseDTO.FreteInfo freteInfo = new FreteResponseDTO.FreteInfo();
        freteInfo.setValorPAC(envio.getValorPAC());
        freteInfo.setPrazoPAC(envio.getPrazoPAC());
        freteInfo.setValorSEDEX(envio.getValorSEDEX());
        freteInfo.setPrazoSEDEX(envio.getPrazoSEDEX());
        dto.setFrete(freteInfo);

        return dto;
    }

    public void updateEntityFromDTO(EnvioRequestDTO dto, Envio envio) {
        envio.setNomeRemetente(dto.getNomeRemetente());
        envio.setEndereco(dto.getEndereco());
        envio.setCepOrigem(dto.getCepOrigem());
        envio.setCepDestino(dto.getCepDestino());
        envio.setLarguraCaixa(dto.getLarguraCaixa());
        envio.setAlturaCaixa(dto.getAlturaCaixa());
        envio.setComprimentoCaixa(dto.getComprimentoCaixa());
    }
}
