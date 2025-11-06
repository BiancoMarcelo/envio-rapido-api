package com.envio_rapido_api.envio_rapido_api.controller;

import com.envio_rapido_api.envio_rapido_api.client.MelhorEnvioClient;
import com.envio_rapido_api.envio_rapido_api.client.MelhorEnvioRequest;
import com.envio_rapido_api.envio_rapido_api.client.MelhorEnvioResponse;
import org.springframework.web.bind.annotation.*;

import java.util.List;


@RestController
@RequestMapping("/frete")
public class FreteController {

    private final MelhorEnvioClient melhorEnvioClient = new MelhorEnvioClient();

    @PostMapping("/calcular")
    public List<MelhorEnvioResponse> calcularFrete(@RequestBody MelhorEnvioRequest request) throws Exception {
        return melhorEnvioClient.calcularFrete(request);
    }
}
