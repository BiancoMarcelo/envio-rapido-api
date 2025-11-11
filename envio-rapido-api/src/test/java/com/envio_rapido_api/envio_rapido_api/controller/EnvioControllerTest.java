package com.envio_rapido_api.envio_rapido_api.controller;

import com.fasterxml.jackson.databind.ObjectMapper;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.AutoConfigureMockMvc;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.http.MediaType;
import org.springframework.test.web.servlet.MockMvc;

import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.jsonPath;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

@SpringBootTest
@AutoConfigureMockMvc
public class EnvioControllerTest {

    @Autowired
    private MockMvc mockMvc;

    @Test
    void deveCriarEnvioComSucesso() throws Exception {
        String body = """
            {
              "nomeRemetente": "Marcelo",
              "cepOrigem": "01001-000",
              "cepDestino": "88058-000",
              "larguraCaixa": 20,
              "alturaCaixa": 10,
              "comprimentoCaixa": 15
            }
        """;

        mockMvc.perform(post("/envios")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(body))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.nomeRemetente").value("Marcelo"));
    }
}
