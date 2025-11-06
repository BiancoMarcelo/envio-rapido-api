package com.envio_rapido_api.envio_rapido_api.service;

import com.envio_rapido_api.envio_rapido_api.dto.EnvioRequestDTO;
import com.envio_rapido_api.envio_rapido_api.dto.EnvioResponseDTO;
import com.envio_rapido_api.envio_rapido_api.exception.RecursoNaoEncontradoException;
import com.envio_rapido_api.envio_rapido_api.exception.RequisicaoInvalidaException;
import com.envio_rapido_api.envio_rapido_api.model.Envio;
import com.envio_rapido_api.envio_rapido_api.model.Usuario;
import com.envio_rapido_api.envio_rapido_api.repository.EnvioRepository;
import com.envio_rapido_api.envio_rapido_api.repository.UsuarioRepository;
import jakarta.servlet.http.HttpServletResponse;
import org.modelmapper.ModelMapper;
import org.springframework.stereotype.Service;
import java.util.List;
import java.util.Optional;



@Service
public class EnvioService {

    private final EnvioRepository envioRepository;
    private final UsuarioRepository usuarioRepository;

    public EnvioService(EnvioRepository envioRepository, UsuarioRepository usuarioRepository, ModelMapper modelMapper) {
        this.envioRepository = envioRepository;
        this.usuarioRepository = usuarioRepository;
        this.modelMapper = modelMapper;
    }

    public EnvioResponseDTO toResponseDTO(Envio envio) {
        return modelMapper.map(envio, EnvioResponseDTO.class);
    }

    public Envio fromRequestDTO(EnvioRequestDTO dto) {
        return modelMapper.map(dto, Envio.class);
    }

    private final ModelMapper modelMapper;

    public Envio validarEnvio(Envio envio) {
        if (envio.getEndereco() == null || envio.getEndereco().isEmpty() ||
        envio.getNomeRemetente() == null || envio.getNomeRemetente().isEmpty() ||
        envio.getCepOrigem() == null || envio.getCepOrigem().isEmpty() ||
        envio.getCepDestino() == null || envio.getCepDestino().isEmpty()) {
            throw new RequisicaoInvalidaException("Solicitação inválida: campos obrigatórios ausentes.");
        }
        return envioRepository.save(envio);
    }

    public EnvioResponseDTO criarEnvio(EnvioRequestDTO  dto) {
        Usuario usuarioLogado = UsuarioService.getUsuarioLogado();
        Envio envio = modelMapper.map(dto, Envio.class);
        envio.setUsuario(usuarioLogado);
        Envio salvo = envioRepository.save(envio);
        return modelMapper.map(salvo, EnvioResponseDTO.class);
    }

    public List<EnvioResponseDTO> listarEnvios () {
        Usuario usuarioLogado = UsuarioService.getUsuarioLogado();
        List<Envio> envios = envioRepository.encontrarPorUsuario(usuarioLogado);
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
