package com.envio_rapido_api.envio_rapido_api.service;

import com.envio_rapido_api.envio_rapido_api.config.RabbitConfig;
import com.envio_rapido_api.envio_rapido_api.dto.FreteResponseDTO;
import org.springframework.amqp.rabbit.core.RabbitTemplate;
import org.springframework.stereotype.Service;

@Service
public class FretePublisher {

    private final RabbitTemplate rabbitTemplate;

    public FretePublisher(RabbitTemplate rabbitTemplate) {
        this.rabbitTemplate = rabbitTemplate;
    }

    public void publicarMensagem(FreteResponseDTO mensagem) {
        rabbitTemplate.convertAndSend(RabbitConfig.FILA_CALCULO_FRETE, mensagem);
        System.out.println("Mensagem publicada na fila: " + RabbitConfig.FILA_CALCULO_FRETE);
    }
}
