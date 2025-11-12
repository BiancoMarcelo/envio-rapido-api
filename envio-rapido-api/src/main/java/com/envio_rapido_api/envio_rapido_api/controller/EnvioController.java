package com.envio_rapido_api.envio_rapido_api.controller;

import com.envio_rapido_api.envio_rapido_api.dto.EnvioRequestDTO;
import com.envio_rapido_api.envio_rapido_api.dto.EnvioResponseDTO;
import com.envio_rapido_api.envio_rapido_api.model.Envio;
import com.envio_rapido_api.envio_rapido_api.model.Usuario;
import com.envio_rapido_api.envio_rapido_api.service.EnvioService;
import jakarta.validation.Valid;
import org.springframework.boot.autoconfigure.graphql.GraphQlProperties;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/envios")
@CrossOrigin
public class EnvioController {

    private final EnvioService envioService;

    public EnvioController(EnvioService envioService) {
        this.envioService = envioService;
    }

    @GetMapping
    public ResponseEntity<List<EnvioResponseDTO>> listarEnvios() {
        return ResponseEntity.ok(envioService.listarEnvios());
    }

    @GetMapping("/{id}")
    public ResponseEntity<EnvioResponseDTO> listarEnviosPorId(@PathVariable Long id) {
        EnvioResponseDTO dto = envioService.listarEnvioPorId(id);
        return ResponseEntity.ok(dto);
    }

    @PostMapping
    public ResponseEntity<EnvioResponseDTO> criarNovoEnvio(@Valid @RequestBody EnvioRequestDTO dto){
        EnvioResponseDTO response = envioService.criarEnvio(dto);
        return ResponseEntity.status(HttpStatus.CREATED).body(response);
    }

    @PutMapping("/{id}")
    public ResponseEntity<EnvioResponseDTO> atualizarEnvio(@PathVariable Long id,
                                                           @RequestBody EnvioRequestDTO dto) {
        EnvioResponseDTO atualizado = envioService.atualizarEnvio(id, dto);
        return ResponseEntity.ok(atualizado);

    }

    @DeleteMapping("/{id}")
    public ResponseEntity<EnvioResponseDTO> deletarEnvio(@PathVariable Long id) {
        envioService.deletarEnvio(id);
        return ResponseEntity.noContent().build();
    }

    @RequestMapping(method = RequestMethod.HEAD)
    public ResponseEntity<Void> verificarEnvios() {
        List<EnvioResponseDTO> envios = envioService.listarEnvios();

        if (envios.isEmpty()) {
            return ResponseEntity.noContent().build();
        }

        return ResponseEntity.ok()
                .header("X-total-Count", String.valueOf(envios.size()))
                .build();
    }

    @RequestMapping(method = RequestMethod.OPTIONS)
    public ResponseEntity<Void> optionsEnvios() {
        return ResponseEntity.ok()
                .allow(
                        org.springframework.http.HttpMethod.GET,
                        org.springframework.http.HttpMethod.POST,
                        org.springframework.http.HttpMethod.HEAD,
                        org.springframework.http.HttpMethod.OPTIONS
                )
                .header("X-API-Version", "1.0")
                .header("X-Resource-Description", "Coleção de envios")
                .build();
    }


}
