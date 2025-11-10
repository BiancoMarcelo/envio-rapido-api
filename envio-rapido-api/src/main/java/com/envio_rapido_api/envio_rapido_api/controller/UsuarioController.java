package com.envio_rapido_api.envio_rapido_api.controller;

import com.envio_rapido_api.envio_rapido_api.dto.LoginDTO;
import com.envio_rapido_api.envio_rapido_api.dto.TokenDTO;
import com.envio_rapido_api.envio_rapido_api.dto.UsuarioRequestDTO;
import com.envio_rapido_api.envio_rapido_api.dto.UsuarioResponseDTO;
import com.envio_rapido_api.envio_rapido_api.model.Usuario;
import com.envio_rapido_api.envio_rapido_api.security.JwtService;
import com.envio_rapido_api.envio_rapido_api.service.UsuarioService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/auth")
public class UsuarioController {

    private final UsuarioService usuarioService;
    private final JwtService jwtService;

    public UsuarioController(UsuarioService usuarioService, JwtService jwtService) {
        this.usuarioService = usuarioService;
        this.jwtService = jwtService;
    }

    @PostMapping("/register")
    public ResponseEntity<UsuarioResponseDTO> cadastrarUsuario(@RequestBody UsuarioRequestDTO dto) {
        UsuarioResponseDTO responseDTO = usuarioService.criarUsuario(dto);

        Usuario usuarioTemp = new Usuario();
        usuarioTemp.setNomeUsuario(responseDTO.getNomeUsuario());
        String token = jwtService.gerarToken(usuarioTemp);
        responseDTO.setToken(token);

        return ResponseEntity.status(HttpStatus.CREATED).body(responseDTO);
    }

    @PostMapping("/login")
    public ResponseEntity<TokenDTO> login(@RequestBody LoginDTO dto) {
        Usuario usuario = usuarioService.autenticarUsuario(dto);
        String token = jwtService.gerarToken(usuario);

        return ResponseEntity.ok(new TokenDTO(token));
    }


}
