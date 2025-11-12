package com.envio_rapido_api.envio_rapido_api.mapper;

import com.envio_rapido_api.envio_rapido_api.client.MelhorEnvioRequest;
import com.envio_rapido_api.envio_rapido_api.client.MelhorEnvioResponse;
import com.envio_rapido_api.envio_rapido_api.dto.EnvioRequestDTO;
import com.envio_rapido_api.envio_rapido_api.dto.FreteResponseDTO;
import org.springframework.stereotype.Component;

import java.util.Collections;
import java.util.List;


@Component
public class FreteMapper {

    public MelhorEnvioRequest toMelhorEnvioRequest(EnvioRequestDTO dto) {
        MelhorEnvioRequest.From from = new MelhorEnvioRequest.From(
                dto.getCepOrigem().replaceAll("\\D", "")
        );

        MelhorEnvioRequest.To to = new MelhorEnvioRequest.To(
                dto.getCepDestino().replaceAll("\\D", "")
        );

        MelhorEnvioRequest.Product product = new MelhorEnvioRequest.Product(
                1L,
                dto.getLarguraCaixa(),
                dto.getAlturaCaixa(),
                dto.getComprimentoCaixa(),
                0.5,
                100.0,
                1
        );

        MelhorEnvioRequest.Options options = new MelhorEnvioRequest.Options(false, false, false);

        return new MelhorEnvioRequest(
                from,
                to,
                Collections.singletonList(product),
                options,
                "1,2"
        );
    }

    public FreteResponseDTO toFreteResponseDTO(
            EnvioRequestDTO dto,
            List<MelhorEnvioResponse> respostas
    ) {
        FreteResponseDTO response = new FreteResponseDTO();
        response.setNomeRemetente(dto.getNomeRemetente());
        response.setCepOrigem(dto.getCepOrigem());
        response.setCepDestino(dto.getCepDestino());

        FreteResponseDTO.FreteInfo freteInfo = new FreteResponseDTO.FreteInfo();

        boolean temPAC = false;
        boolean temSEDEX = false;

        for (MelhorEnvioResponse r : respostas) {
            String serviceId = String.valueOf(r.getId());

            if ("1".equals(serviceId)) {
                temPAC = true;
                if (r.getError() != null && !r.getError().isEmpty()) {
                    freteInfo.setValorPAC(r.getError());
                    freteInfo.setPrazoPAC(r.getError());
                } else {
                    Double valor = r.getPrice() != null ? Double.parseDouble(r.getPrice()) : null;
                    Integer prazo = r.getDelivery_time();
                    freteInfo.setValorPAC(valor);
                    freteInfo.setPrazoPAC(prazo);
                }
            }

            else if ("2".equals(serviceId)) {
                temSEDEX = true;
                if (r.getError() != null && !r.getError().isEmpty()) {
                    freteInfo.setValorSEDEX(r.getError());
                    freteInfo.setPrazoSEDEX(r.getError());
                } else {
                    Double valor = r.getPrice() != null ? Double.parseDouble(r.getPrice()) : null;
                    Integer prazo = r.getDelivery_time();
                    freteInfo.setValorSEDEX(valor);
                    freteInfo.setPrazoSEDEX(prazo);
                }
            }
        }

        response.setFrete(freteInfo);

        boolean algumSucesso = (freteInfo.getValorPAC() instanceof Double) ||
                (freteInfo.getValorSEDEX() instanceof Double);

        if (algumSucesso) {
            response.setMensagem("Cálculo de frete realizado com sucesso.");
        } else {
            response.setMensagem("Nenhum serviço de frete disponível para este trecho.");
        }

        return response;
    }
}
