package com.envio_rapido_api.envio_rapido_api.service;

import com.envio_rapido_api.envio_rapido_api.config.RabbitConfig;
import com.envio_rapido_api.envio_rapido_api.dto.FreteResponseDTO;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import org.springframework.amqp.rabbit.core.RabbitTemplate;

import static org.mockito.ArgumentMatchers.any;
import static org.mockito.ArgumentMatchers.eq;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
@DisplayName("Testes do FretePublisher")
class FretePublisherTest {

    @Mock
    private RabbitTemplate rabbitTemplate;

    @InjectMocks
    private FretePublisher fretePublisher;

    private FreteResponseDTO freteResponseDTO;

    @BeforeEach
    void setUp() {
        freteResponseDTO = new FreteResponseDTO();
        freteResponseDTO.setMensagem("Cálculo realizado com sucesso");

        FreteResponseDTO.FreteInfo frete = new FreteResponseDTO.FreteInfo();
        frete.setValorPAC(25.50);
        frete.setPrazoPAC(5);
        frete.setValorSEDEX(45.80);
        frete.setPrazoSEDEX(2);

        freteResponseDTO.setFrete(frete);
    }

    @Test
    @DisplayName("Deve publicar mensagem na fila com sucesso")
    void devePublicarMensagemNaFilaComSucesso() {

        fretePublisher.publicarMensagem(freteResponseDTO);

        verify(rabbitTemplate, times(1))
                .convertAndSend(eq(RabbitConfig.FILA_CALCULO_FRETE), eq(freteResponseDTO));
    }

    @Test
    @DisplayName("Deve chamar rabbitTemplate com os parâmetros corretos")
    void deveChamarRabbitTemplateComParametrosCorretos() {

        fretePublisher.publicarMensagem(freteResponseDTO);

        verify(rabbitTemplate).convertAndSend(
                eq(RabbitConfig.FILA_CALCULO_FRETE),
                any(FreteResponseDTO.class)
        );
    }

    @Test
    @DisplayName("Deve publicar várias mensagens consecutivamente")
    void devePublicarVariasMensagensConsecutivamente() {

        FreteResponseDTO mensagem1 = new FreteResponseDTO();
        mensagem1.setMensagem("Mensagem 1");

        FreteResponseDTO mensagem2 = new FreteResponseDTO();
        mensagem2.setMensagem("Mensagem 2");

        FreteResponseDTO mensagem3 = new FreteResponseDTO();
        mensagem3.setMensagem("Mensagem 3");

        fretePublisher.publicarMensagem(mensagem1);
        fretePublisher.publicarMensagem(mensagem2);
        fretePublisher.publicarMensagem(mensagem3);

        verify(rabbitTemplate, times(3)).convertAndSend(
                eq(RabbitConfig.FILA_CALCULO_FRETE),
                any(FreteResponseDTO.class)
        );
    }
}
