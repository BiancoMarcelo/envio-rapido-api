package com.envio_rapido_api.envio_rapido_api.service;

import com.envio_rapido_api.envio_rapido_api.client.MelhorEnvioClient;
import com.envio_rapido_api.envio_rapido_api.client.MelhorEnvioRequest;
import com.envio_rapido_api.envio_rapido_api.client.MelhorEnvioResponse;
import com.envio_rapido_api.envio_rapido_api.dto.EnvioRequestDTO;
import com.envio_rapido_api.envio_rapido_api.dto.EnvioResponseDTO;
import com.envio_rapido_api.envio_rapido_api.dto.FreteResponseDTO;
import com.envio_rapido_api.envio_rapido_api.exception.RecursoNaoEncontradoException;
import com.envio_rapido_api.envio_rapido_api.exception.RequisicaoInvalidaException;
import com.envio_rapido_api.envio_rapido_api.model.Envio;
import com.envio_rapido_api.envio_rapido_api.model.Usuario;
import com.envio_rapido_api.envio_rapido_api.repository.EnvioRepository;
import com.envio_rapido_api.envio_rapido_api.repository.UsuarioRepository;
import org.modelmapper.ModelMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestTemplate;

import java.util.List;
import java.util.Map;


@Service
public class EnvioService {

    private final EnvioRepository envioRepository;
    private final UsuarioRepository usuarioRepository;
    private final FreteService freteService;

    @Autowired
    public EnvioService(EnvioRepository envioRepository, UsuarioRepository usuarioRepository, FreteService freteService, ModelMapper modelMapper) {
        this.envioRepository = envioRepository;
        this.usuarioRepository = usuarioRepository;
        this.freteService = freteService;
        this.modelMapper = modelMapper;
    }

    public EnvioResponseDTO toResponseDTO(Envio envio) {
        return modelMapper.map(envio, EnvioResponseDTO.class);
    }

    public Envio fromRequestDTO(EnvioRequestDTO dto) {
        return modelMapper.map(dto, Envio.class);
    }

    private final ModelMapper modelMapper;

        public EnvioResponseDTO criarEnvio(EnvioRequestDTO dto) {
        EnvioResponseDTO response = new EnvioResponseDTO();

        try {
            Usuario usuarioLogado = UsuarioService.getUsuarioLogado();

            FreteResponseDTO freteResponse = freteService.calcularFrete(dto);

            if (freteResponse.getMensagem() != null && freteResponse.getMensagem().toLowerCase().contains("inválido")) {
                response.setMensagem("CEP inválido.");
                return response;
            }

            Envio envio = modelMapper.map(dto, Envio.class);
            envio.setUsuario(usuarioLogado);
            envio.setPrazoPAC(freteResponse.getFrete().getPrazoPAC());
            envio.setValorPAC(freteResponse.getFrete().getValorPAC());
            envio.setPrazoSEDEX(freteResponse.getFrete().getPrazoSEDEX());
            envio.setValorSEDEX(freteResponse.getFrete().getValorSEDEX());

            Envio salvo = envioRepository.save(envio);
            response = modelMapper.map(salvo, EnvioResponseDTO.class);
            response.setFrete(freteResponse.getFrete());
            response.setMensagem(
                    freteResponse.getMensagem() != null
                            ? freteResponse.getMensagem()
                            : "Cálculo de frete realizado com sucesso!"
            );

            return response;

        } catch (Exception e) {
            e.printStackTrace();
            response.setMensagem("Erro ao calcular o frete: " + e.getMessage());
            return response;
        }
    }

    public List<EnvioResponseDTO> listarEnvios () {
        Usuario usuarioLogado = UsuarioService.getUsuarioLogado();
        List<Envio> envios = envioRepository.findByUsuario(usuarioLogado);
        return envios.stream()
                .map(envio -> modelMapper.map(envio, EnvioResponseDTO.class))
                .toList();
    }

    public EnvioResponseDTO listarEnvioPorId (Long id) {
        Envio listagem = envioRepository.findById(id)
                .orElseThrow(() -> new RecursoNaoEncontradoException("Envio não encontrado"));
        return modelMapper.map(listagem, EnvioResponseDTO.class);

    }

    public EnvioResponseDTO atualizarEnvio(Long id, EnvioRequestDTO dto) {
        Envio envioExistente = envioRepository.findById(id)
                .orElseThrow(()-> new RecursoNaoEncontradoException("Envio não encontrado"));
        modelMapper.map(dto, envioExistente);
        Envio envioAtualizado = envioRepository.save(envioExistente);
        return modelMapper.map(envioAtualizado, EnvioResponseDTO.class);
    }

    public void deletarEnvio (Long id){
        Envio envioExistente = envioRepository.findById(id)
                .orElseThrow(() -> new RecursoNaoEncontradoException("Envio não encontrado"));
        envioRepository.delete(envioExistente);
    }


}
