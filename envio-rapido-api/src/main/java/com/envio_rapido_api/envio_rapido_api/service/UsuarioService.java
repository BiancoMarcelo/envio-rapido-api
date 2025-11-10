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

@Service
public class UsuarioService implements UserDetailsService{

    private final UsuarioRepository usuarioRepository;
    private final PasswordEncoder passwordEncoder;

    @Autowired
    public UsuarioService(UsuarioRepository usuarioRepository,
                          PasswordEncoder passwordEncoder) {
        this.usuarioRepository = usuarioRepository;
        this.passwordEncoder = passwordEncoder;
    }

    @Override
    public UserDetails loadUserByUsername(String nomeUsuario) throws UsernameNotFoundException {
        return usuarioRepository.findByNomeUsuario(nomeUsuario)
                .orElseThrow(() -> new UsernameNotFoundException("Usuário não encontrado: " + nomeUsuario));
    }

    public UsuarioResponseDTO criarUsuario(UsuarioRequestDTO dto) {
        String nomePadronizado = dto.getNomeUsuario().toLowerCase();
        usuarioRepository.findByNomeUsuario(nomePadronizado)
                .ifPresent(u -> {
                    throw new RequisicaoInvalidaException("Usuário já cadastrado");
                });
        Usuario usuario = new Usuario();
        usuario.setNomeUsuario(nomePadronizado);
        usuario.setSenhaUsuario(passwordEncoder.encode(dto.getSenha()));

        Usuario usuarioSalvo = usuarioRepository.save(usuario);

        UsuarioResponseDTO responseDTO = new UsuarioResponseDTO();
        responseDTO.setId(usuarioSalvo.getId());
        responseDTO.setNomeUsuario(usuarioSalvo.getNomeUsuario());

        return responseDTO;
    }

    public Usuario autenticarUsuario(LoginDTO dto) {
        String nomePadronizado = dto.getNomeUsuario().toLowerCase();

        Usuario usuario = usuarioRepository.findByNomeUsuario(nomePadronizado)
                        .orElseThrow(()-> new UsernameNotFoundException
                                ("Nome de usuário não encontrado"));

        if (!passwordEncoder.matches(dto.getSenha(), usuario.getSenhaUsuario())) {
            throw new RequisicaoInvalidaException("Senha inválida");

        }
               return usuario;

    }

    public Usuario buscarPorNome(String nomeUsuario) {
        return usuarioRepository.findByNomeUsuario(nomeUsuario)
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
