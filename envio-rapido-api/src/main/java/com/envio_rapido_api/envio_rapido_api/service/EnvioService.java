package com.envio_rapido_api.envio_rapido_api.service;

import com.envio_rapido_api.envio_rapido_api.dto.EnvioRequestDTO;
import com.envio_rapido_api.envio_rapido_api.dto.EnvioResponseDTO;
import com.envio_rapido_api.envio_rapido_api.dto.FreteResponseDTO;
import com.envio_rapido_api.envio_rapido_api.exception.RecursoNaoEncontradoException;
import com.envio_rapido_api.envio_rapido_api.mapper.EnvioMapper;
import com.envio_rapido_api.envio_rapido_api.model.Envio;
import com.envio_rapido_api.envio_rapido_api.model.Usuario;
import com.envio_rapido_api.envio_rapido_api.repository.EnvioRepository;
import lombok.extern.slf4j.Slf4j;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.stream.Collectors;

@Service
@Slf4j
public class EnvioService {

    private static final Logger logger = LoggerFactory.getLogger(EnvioService.class);

    private final EnvioRepository envioRepository;
    private final FreteService freteService;
    private final EnvioMapper envioMapper;

    public EnvioService(
            EnvioRepository envioRepository,
            FreteService freteService,
            EnvioMapper envioMapper
    ) {
        this.envioRepository = envioRepository;
        this.freteService = freteService;
        this.envioMapper = envioMapper;
    }

    @Transactional
    public EnvioResponseDTO criarEnvio(EnvioRequestDTO dto) {
        log.info("Criando novo envio");
        Usuario usuarioLogado = UsuarioService.getUsuarioLogado();

        FreteResponseDTO freteResponse = freteService.calcularFrete(dto);

        if (freteResponse.getMensagem() != null &&
                freteResponse.getMensagem().toLowerCase().contains("inválido")) {
            log.info("Erro no get mensagem");
            EnvioResponseDTO errorResponse = new EnvioResponseDTO();
            errorResponse.setMensagem(freteResponse.getMensagem());
            return errorResponse;
        }

        Envio envio = envioMapper.toEntity(dto);
        envio.setUsuario(usuarioLogado);

        if (freteResponse.getFrete() != null) {
            FreteResponseDTO.FreteInfo frete = freteResponse.getFrete();
            if (frete.getValorPAC() instanceof Double) {
                envio.setValorPAC((Double) frete.getValorPAC());
            }
            if (frete.getValorPAC() instanceof Integer) {
                envio.setPrazoPAC((Integer) frete.getPrazoPAC());
            }

            if (frete.getValorSEDEX() instanceof Double) {
                envio.setValorSEDEX((Double) frete.getValorSEDEX());
            }
            if (frete.getPrazoSEDEX() instanceof Integer) {
                envio.setPrazoSEDEX((Integer) frete.getPrazoSEDEX());
            }

        }

        Envio envioSalvo = envioRepository.save(envio);
        logger.info("Envio criado com ID: {}", envioSalvo.getId());

        EnvioResponseDTO response = envioMapper.toResponseDTO(envioSalvo);
        response.setFrete(freteResponse.getFrete());
        response.setMensagem(freteResponse.getMensagem());

        return response;
    }

    @Transactional(readOnly = true)
    public List<EnvioResponseDTO> listarEnvios() {
        Usuario usuarioLogado = UsuarioService.getUsuarioLogado();
        List<Envio> envios = envioRepository.findByUsuario(usuarioLogado);

        return envios.stream()
                .map(envioMapper::toResponseDTO)
                .collect(Collectors.toList());
    }

    @Transactional(readOnly = true)
    public EnvioResponseDTO listarEnvioPorId(Long id) {
        Envio envio = buscarEnvioPorId(id);
        return envioMapper.toResponseDTO(envio);
    }

    @Transactional
    public EnvioResponseDTO atualizarEnvio(Long id, EnvioRequestDTO dto) {
        Envio envioExistente = buscarEnvioPorId(id);

        envioMapper.updateEntityFromDTO(dto, envioExistente);

        Envio envioAtualizado = envioRepository.save(envioExistente);
        logger.info("Envio {} atualizado", id);

        return envioMapper.toResponseDTO(envioAtualizado);
    }

    @Transactional
    public void deletarEnvio(Long id) {
        Envio envio = buscarEnvioPorId(id);
        envioRepository.delete(envio);
        logger.info("Envio {} deletado", id);
    }

    private Envio buscarEnvioPorId(Long id) {
        return envioRepository.findById(id)
                .orElseThrow(() -> new RecursoNaoEncontradoException("Envio não encontrado com ID: " + id));
    }
}