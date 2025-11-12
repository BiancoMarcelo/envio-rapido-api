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
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class FreteService {

    private static final Logger logger = LoggerFactory.getLogger(FreteService.class);

    private final MelhorEnvioClient melhorEnvioClient;
    private final FreteMapper freteMapper;
    private final ValidacaoCep validacaoCep;
    private final CepUtils cepUtils;
    private final FretePublisher fretePublisher;

    public FreteService(
            MelhorEnvioClient melhorEnvioClient,
            FreteMapper freteMapper,
            ValidacaoCep validacaoCep,
            CepUtils cepUtils,
            FretePublisher fretePublisher
    ) {
        this.melhorEnvioClient = melhorEnvioClient;
        this.freteMapper = freteMapper;
        this.validacaoCep = validacaoCep;
        this.cepUtils = cepUtils;
        this.fretePublisher = fretePublisher;
    }

    public FreteResponseDTO calcularFrete(EnvioRequestDTO dto) {
        try {
            validarFormatoCeps(dto);

            validarExistenciaCeps(dto);

            MelhorEnvioRequest request = freteMapper.toMelhorEnvioRequest(dto);

            List<MelhorEnvioResponse> respostas = melhorEnvioClient.calcularFrete(request);

            logResultados(respostas);

            FreteResponseDTO response = freteMapper.toFreteResponseDTO(dto, respostas);

            if (response.getFrete() != null) {
                fretePublisher.publicarMensagem(response);
            }

            return response;

        } catch (RequisicaoInvalidaException e) {
            throw e;
        } catch (Exception e) {
            logger.error("Erro ao calcular frete", e);

            FreteResponseDTO errorResponse = new FreteResponseDTO();
            errorResponse.setMensagem("Erro ao consultar serviço de frete: " + e.getMessage());
            return errorResponse;
        }
    }

    private void validarFormatoCeps(EnvioRequestDTO dto) {
        validacaoCep.validarOuLancarExcecao(dto.getCepOrigem(), "origem");
        validacaoCep.validarOuLancarExcecao(dto.getCepDestino(), "destino");
    }

    private void validarExistenciaCeps(EnvioRequestDTO dto) {
        String cepOrigem = validacaoCep.limpar(dto.getCepOrigem());
        String cepDestino = validacaoCep.limpar(dto.getCepDestino());

        if (!cepUtils.existeNaBase(cepOrigem)) {
            throw new RequisicaoInvalidaException("CEP de origem não encontrado na base dos Correios");
        }

        if (!cepUtils.existeNaBase(cepDestino)) {
            throw new RequisicaoInvalidaException("CEP de destino não encontrado na base dos Correios");
        }
    }

    private void logResultados(List<MelhorEnvioResponse> respostas) {
        logger.info("\n========== FRETES DISPONÍVEIS ==========");
        respostas.forEach(r -> {
            if (r.getError() != null && !r.getError().isEmpty()) {
                logger.warn("Serviço: {} | Erro: {}", r.getName(), r.getError());
            } else {
                logger.info("Serviço: {} | Empresa: {} | Preço: R$ {} | Prazo: {} dias úteis",
                        r.getName(),
                        r.getCompany() != null ? r.getCompany().getName() : "N/A",
                        r.getPrice(),
                        r.getDelivery_time()
                );
            }
        });
        logger.info("=========================================\n");
    }
}
