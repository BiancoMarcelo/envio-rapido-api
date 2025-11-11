package com.envio_rapido_api.envio_rapido_api.service;

import com.envio_rapido_api.envio_rapido_api.client.MelhorEnvioClient;
import com.envio_rapido_api.envio_rapido_api.client.MelhorEnvioResponse;
import com.envio_rapido_api.envio_rapido_api.dto.EnvioRequestDTO;
import com.envio_rapido_api.envio_rapido_api.dto.FreteResponseDTO;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.test.util.ReflectionTestUtils;
import org.springframework.web.client.RestTemplate;

import java.util.List;

import static org.hibernate.validator.internal.util.Contracts.assertNotNull;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.mockito.ArgumentMatchers.*;
import static org.mockito.Mockito.when;

@ExtendWith(MockitoExtension.class)
public class FreteServiceTest {


    @InjectMocks
    private FreteService freteService;

    @Mock
    private RestTemplate restTemplate;

    @Test
    void deveCalcularFreteComSucesso() throws Exception {
        ReflectionTestUtils.setField(freteService, "melhorEnvioUrl",
                "https://sandbox.melhorenvio.com.br/api/v2/me/shipment/calculate");
        EnvioRequestDTO dto = new EnvioRequestDTO();
        dto.setCepOrigem("01001-000");
        dto.setCepDestino("88058-000");
        dto.setAlturaCaixa(10);
        dto.setLarguraCaixa(20);
        dto.setComprimentoCaixa(15);

        String fakeJson = "[{\"id\":\"1\",\"name\":\"PAC\",\"price\":\"25.50\",\"delivery_time\":\"5\"}]";

        when(restTemplate.exchange(anyString(), any(), any(), eq(String.class)))
                .thenReturn(new ResponseEntity<>(
                        "[{\"id\": \"1\", \"name\": \"PAC\", \"price\": \"25.50\", \"delivery_time\": \"5\"}]",
                        HttpStatus.OK
                ));

        FreteResponseDTO response = freteService.calcularFrete(dto);

        assertNotNull(response);
        assertEquals("Cálculo de frete realizado com sucesso.", response.getMensagem());
        assertNotNull(response.getFrete());
        assertEquals(25.50, response.getFrete().getValorPAC());
    }
}
