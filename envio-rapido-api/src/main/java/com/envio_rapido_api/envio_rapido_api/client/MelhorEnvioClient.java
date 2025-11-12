package com.envio_rapido_api.envio_rapido_api.client;

import com.fasterxml.jackson.core.type.TypeReference;
import com.fasterxml.jackson.databind.ObjectMapper;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.http.*;
import org.springframework.stereotype.Component;
import org.springframework.web.client.RestTemplate;

import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

@Component
public class MelhorEnvioClient {

    private static final Logger logger = LoggerFactory.getLogger(MelhorEnvioClient.class);

    private final RestTemplate restTemplate;
    private final ObjectMapper objectMapper;

    @Value("${melhorenvio.api.url}")
    private String apiUrl;

    @Value("${melhorenvio.api.token}")
    private String token;

    public MelhorEnvioClient(RestTemplate restTemplate, ObjectMapper objectMapper) {
        this.restTemplate = restTemplate;
        this.objectMapper = objectMapper;
    }

    public List<MelhorEnvioResponse> calcularFrete(MelhorEnvioRequest request) throws Exception {
        HttpHeaders headers = new HttpHeaders();
        headers.setContentType(MediaType.APPLICATION_JSON);
        headers.set("Authorization", "Bearer " + token);

        String requestBody = objectMapper.writeValueAsString(request);
        HttpEntity<String> entity = new HttpEntity<>(requestBody, headers);

        logger.info("Enviando requisição para Melhor Envio: {}", apiUrl);

        ResponseEntity<String> response = restTemplate.postForEntity(apiUrl, entity, String.class);

        List<MelhorEnvioResponse> respostas = objectMapper.readValue(
                response.getBody(),
                objectMapper.getTypeFactory().constructCollectionType(List.class, MelhorEnvioResponse.class)
        );

        logger.info("Recebidas {} opções de frete", respostas.size());

        return respostas;
    }
}
