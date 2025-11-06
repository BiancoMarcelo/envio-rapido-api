package com.envio_rapido_api.envio_rapido_api.service;


import com.envio_rapido_api.envio_rapido_api.dto.LoginDTO;
import com.envio_rapido_api.envio_rapido_api.dto.UsuarioRequestDTO;
import com.envio_rapido_api.envio_rapido_api.dto.UsuarioResponseDTO;
import com.envio_rapido_api.envio_rapido_api.exception.RecursoNaoEncontradoException;
import com.envio_rapido_api.envio_rapido_api.exception.RequisicaoInvalidaException;
import com.envio_rapido_api.envio_rapido_api.model.Usuario;
import com.envio_rapido_api.envio_rapido_api.repository.UsuarioRepository;
import com.envio_rapido_api.envio_rapido_api.security.JwtService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;

import java.util.Optional;

@Service
public class UsuarioService implements UserDetailsService{

    private final UsuarioRepository usuarioRepository;
    private final PasswordEncoder passwordEncoder;
    private JwtService jwtService;

    @Autowired
    public UsuarioService(UsuarioRepository usuarioRepository,
                          PasswordEncoder passwordEncoder, JwtService jwtService) {
        this.usuarioRepository = usuarioRepository;
        this.passwordEncoder = passwordEncoder;
        this.jwtService = jwtService;
    }

    @Override
    public UserDetails loadUserByUsername(String nomeUsuario) throws UsernameNotFoundException {
        return usuarioRepository.encontrarPorNomeDeUsuario(nomeUsuario)
                .orElseThrow(() -> new UsernameNotFoundException("Usuário não encontrado: " + nomeUsuario));
    }

    public UsuarioService(UsuarioRepository usuarioRepository, PasswordEncoder passwordEncoder) {
        this.usuarioRepository = usuarioRepository;
        this.passwordEncoder = passwordEncoder;
    }

    public UsuarioResponseDTO criarUsuario(UsuarioRequestDTO dto) {
        String nomePadronizado = dto.getNomeUsuario().toLowerCase();
        usuarioRepository.encontrarPorNomeDeUsuario(nomePadronizado)
                .ifPresent(u -> {
                    throw new RequisicaoInvalidaException("Usuário já cadastrado");
                });
        Usuario usuario = new Usuario();
        usuario.setNomeUsuario(nomePadronizado);
        usuario.setSenhaUsuario(passwordEncoder.encode(dto.getSenha()));

        Usuario usuarioSalvo = usuarioRepository.save(usuario);
        String gerarToken = jwtService.gerarToken(usuarioSalvo);

        UsuarioResponseDTO responseDTO = new UsuarioResponseDTO();
        responseDTO.setId(usuarioSalvo.getId());
        responseDTO.setNomeUsuario(usuarioSalvo.getNomeUsuario());
        responseDTO.setToken(gerarToken);

        return responseDTO;
    }

    public Usuario autenticarUsuario(LoginDTO dto) {
        String nomePadronizado = dto.getNomeUsuario().toLowerCase();

        Usuario usuario = usuarioRepository.encontrarPorNomeDeUsuario(nomePadronizado)
                        .orElseThrow(()-> new UsernameNotFoundException
                                ("Nome de usuário não encontrado"));

        if (!passwordEncoder.matches(dto.getSenha(), usuario.getSenhaUsuario())) {
            throw new RequisicaoInvalidaException("Senha inválida");

        }
        String token = jwtService.gerarToken(usuario);


        return usuario;

    }

    public Usuario buscarPorNome(String nomeUsuario) {
        return usuarioRepository.encontrarPorNomeDeUsuario(nomeUsuario)
                .orElseThrow(()-> new RecursoNaoEncontradoException("Usuário não encontrado"));
    }

    public static Usuario getUsuarioLogado() {
        Authentication authentication = SecurityContextHolder.getContext().getAuthentication();

        if (authentication == null || !authentication.isAuthenticated()) {
            throw new RuntimeException("Usuário não autenticado");
        }

        return (Usuario) authentication.getPrincipal();
    }

}
