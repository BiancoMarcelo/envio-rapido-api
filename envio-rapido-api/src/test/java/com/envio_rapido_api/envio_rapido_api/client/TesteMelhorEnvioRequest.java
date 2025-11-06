package com.envio_rapido_api.envio_rapido_api.client;

import com.fasterxml.jackson.databind.ObjectMapper;

import java.util.List;
import java.util.Map;

public class TesteMelhorEnvioRequest {
    public static void main(String[] args) throws Exception {

        MelhorEnvioRequest.From from = new MelhorEnvioRequest.From("01001000");
        MelhorEnvioRequest.To to = new MelhorEnvioRequest.To("20040030");

        MelhorEnvioRequest.Product produto = new MelhorEnvioRequest.Product
                (1L, 10, 5, 15, 0.5, 100, 1);
        MelhorEnvioRequest.Options options = new MelhorEnvioRequest.Options
                (false, false, false);

        MelhorEnvioRequest request = new MelhorEnvioRequest
                (from, to, List.of(produto), options, "1,2");

        ObjectMapper mapper = new ObjectMapper();
        System.out.println(mapper.writeValueAsString(request));

        MelhorEnvioClient client = new MelhorEnvioClient();
        List<Map<String, Object>> resultado = client.calcularFrete(request);

        for (Map<String, Object> item : resultado) {
            System.out.println(item);
        }
    }

}
