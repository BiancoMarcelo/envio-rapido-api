package com.envio_rapido_api.envio_rapido_api.service;

import com.envio_rapido_api.envio_rapido_api.dto.EnvioRequestDTO;
import com.envio_rapido_api.envio_rapido_api.dto.FreteResponseDTO;
import com.fasterxml.jackson.databind.ObjectMapper;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.http.*;
import org.springframework.stereotype.Service;
import org.springframework.web.client.HttpClientErrorException;
import org.springframework.web.client.RestTemplate;

import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Objects;

@Service
public class FreteService {

    private final FretePublisher fretePublisher;

    @Value("${melhorenvio.api.url}")
    private String melhorEnvioUrl;

    @Value("${melhorenvio.api.token}")
    private String melhorEnvioToken;

    public FreteService(FretePublisher fretePublisher) {
        this.fretePublisher = fretePublisher;
    }

    private boolean cepValido(String cep) {
        try {
            RestTemplate restTemplate = new RestTemplate();
            Map<?, ?> response = restTemplate.getForObject("https://viacep.com.br/ws/" + cep + "/json/", Map.class);
            return response != null && !response.containsKey("erro");
        } catch (Exception e) {
            return false;
        }
    }

    public FreteResponseDTO calcularFrete(EnvioRequestDTO dto) {
        FreteResponseDTO response = new FreteResponseDTO();
        response.setNomeRemetente(dto.getNomeRemetente());
        response.setCepOrigem(dto.getCepOrigem());
        response.setCepDestino(dto.getCepDestino());

        FreteResponseDTO.FreteInfo info = new FreteResponseDTO.FreteInfo();

        try {
            RestTemplate restTemplate = new RestTemplate();

            String cepOrigem = dto.getCepOrigem().replaceAll("\\D", "");
            String cepDestino = dto.getCepDestino().replaceAll("\\D", "");

            if (!cepValido(cepOrigem) || !cepValido(cepDestino)) {
                response.setMensagem("CEP inválido");
                return response;
            }

            Map<String, Object> requestBody = new HashMap<>();
            requestBody.put("from", Map.of("postal_code", cepOrigem));
            requestBody.put("to", Map.of("postal_code", cepDestino));
            requestBody.put("services", "1,2");

            Map<String, Object> product = new HashMap<>();
            product.put("id", "1");
            product.put("width", dto.getLarguraCaixa());
            product.put("height", dto.getAlturaCaixa());
            product.put("length", dto.getComprimentoCaixa());
            product.put("weight", 0.5);
            product.put("insurance_value", 100);

            requestBody.put("products", List.of(product));

            HttpHeaders headers = new HttpHeaders();
            headers.setContentType(MediaType.APPLICATION_JSON);
            headers.set("Authorization", "Bearer " + melhorEnvioToken);

            HttpEntity<Map<String, Object>> request = new HttpEntity<>(requestBody, headers);

                    ResponseEntity<String> result = restTemplate.exchange(
                    melhorEnvioUrl,
                    HttpMethod.POST,
                    request,
                    String.class
            );

            ObjectMapper mapper = new ObjectMapper();
            List<Map<String, Object>> fretes = mapper.readValue(result.getBody(), List.class);

            if (fretes.isEmpty()) {
                response.setMensagem("Nenhum serviço de frete retornado pelo Melhor Envio.");
            } else {
                for (Map<String, Object> freteItem : fretes) {
                    if (freteItem == null) continue;

                    String serviceName = (String) freteItem.get("name");
                    String error = (String) freteItem.get("error");
                    String serviceId = Objects.toString(freteItem.get("id"), "");

                    if (error != null && !error.isEmpty()) {
                        System.out.println("Serviço " + serviceName + " (ID: " + serviceId + ") com erro: " + error);
                        if ("1".equals(serviceId) || "PAC".equalsIgnoreCase(serviceName)) {
                            info.setErroPAC(error);
                        } else if ("2".equals(serviceId) || "SEDEX".equalsIgnoreCase(serviceName)) {
                            info.setErroSEDEX(error);
                        }
                        continue;
                    }
                    if ("1".equals(serviceId) || "PAC".equalsIgnoreCase(serviceName)) {
                        info.setValorPAC(safeParseDouble(freteItem.get("price")));
                        info.setPrazoPAC(safeParseInteger(freteItem.get("delivery_time")));
                    } else if ("2".equals(serviceId) || "SEDEX".equalsIgnoreCase(serviceName)) {
                        info.setValorSEDEX(safeParseDouble(freteItem.get("price")));
                        info.setPrazoSEDEX(safeParseInteger(freteItem.get("delivery_time")));
                    }
                }
                response.setMensagem("Cálculo de frete realizado com sucesso.");
            }

        } catch (HttpClientErrorException e) {
            System.err.println("ERRO HTTP ao calcular frete: " + e.getStatusCode());
            System.err.println("Corpo do erro: " + e.getResponseBodyAsString());
            e.printStackTrace();
            response.setMensagem("Erro HTTP (" + e.getStatusCode() + ") ao consultar frete: " + e.getResponseBodyAsString());
        } catch (Exception e) {
            System.err.println("Erro geral ao calcular frete: " + e.getMessage());
            e.printStackTrace();
            response.setMensagem("Erro inesperado ao calcular o frete.");
        }

        response.setFrete(info);
        if (response.getFrete() != null) {
            fretePublisher.publicarMensagem(response);
        }
        return response;
    }


    private Double safeParseDouble(Object value) {
        try {
            return value != null ? Double.parseDouble(value.toString()) : null;
        } catch (NumberFormatException e) {
            System.err.println("AVISO: Não foi possível parsear Double do valor: " + value);
            return null;
        }
    }


    private Integer safeParseInteger(Object value) {
        try {
            return value != null ? Integer.parseInt(value.toString()) : null;
        } catch (NumberFormatException e) {
            System.err.println("AVISO: Não foi possível parsear Integer do valor: " + value);
            return null;
        }
    }
}
