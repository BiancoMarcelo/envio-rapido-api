package com.envio_rapido_api.envio_rapido_api.util;

import org.springframework.stereotype.Component;
import org.springframework.web.client.RestTemplate;

import java.util.Map;

@Component
public class CepUtils {

    private final RestTemplate restTemplate;


    public CepUtils(RestTemplate restTemplate) {
        this.restTemplate = restTemplate;
    }

    public boolean existeNaBase(String cep) {
        try {
            String cepLimpo = cep.replaceAll("\\D", "");
            String url = "https://viacep.com.br/ws/" + cepLimpo + "/json/";
            Map<?, ?> response = restTemplate.getForObject(url, Map.class);
            return response != null && !response.containsKey("erro");
        } catch (Exception e) {
            return false;
        }
    }
}
