package com.envio_rapido_api.envio_rapido_api.controller;

import com.envio_rapido_api.envio_rapido_api.client.MelhorEnvioClient;
import com.envio_rapido_api.envio_rapido_api.client.MelhorEnvioRequest;
import com.envio_rapido_api.envio_rapido_api.client.MelhorEnvioResponse;
import com.envio_rapido_api.envio_rapido_api.dto.EnvioRequestDTO;

import com.envio_rapido_api.envio_rapido_api.dto.EnvioResponseDTO;
import com.envio_rapido_api.envio_rapido_api.dto.FreteResponseDTO;
import com.envio_rapido_api.envio_rapido_api.service.EnvioService;
import com.envio_rapido_api.envio_rapido_api.service.FreteService;
import jakarta.validation.Valid;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Map;


@RestController
@RequestMapping("/frete")
public class FreteController {

   private final EnvioService envioService;
    private final FreteService freteService;


    public FreteController(EnvioService envioService, FreteService freteService) {
        this.envioService = envioService;
        this.freteService = freteService;
    }

    @PostMapping("/calcular")
    public ResponseEntity<?> calcularFrete(@Valid @RequestBody EnvioRequestDTO dto) {
        try {
            FreteResponseDTO resposta = freteService.calcularFrete(dto);
            if ("CEP inválido.".equals(resposta.getMensagem())) {
                return ResponseEntity.badRequest().body(resposta);
            }
            return ResponseEntity.ok(resposta);
        } catch (Exception e) {
            e.printStackTrace();
            return ResponseEntity.internalServerError().body(Map.of("mensagem", "Erro ao calcular frete"));
        }
    }
}
