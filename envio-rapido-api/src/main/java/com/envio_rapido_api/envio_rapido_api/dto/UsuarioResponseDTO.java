package com.envio_rapido_api.envio_rapido_api.dto;

public class UsuarioResponseDTO {
    private Long id;
    private String nomeUsuario;
    private String token;

    public UsuarioResponseDTO(Long id, String nomeUsuario, String token) {
        this.id = id;
        this.nomeUsuario = nomeUsuario;
        this.token = token;
    }

    public UsuarioResponseDTO(Long id, String nomeUsuario) {

    }

    public String getToken() {
        return token;
    }

    public void setToken(String token) {
        this.token = token;
    }

    public UsuarioResponseDTO() {

    }

    public Long getId() {
        return id;
    }

    public String getNomeUsuario() {
        return nomeUsuario;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public void setNomeUsuario(String nomeUsuario) {
        this.nomeUsuario = nomeUsuario;
    }
}
