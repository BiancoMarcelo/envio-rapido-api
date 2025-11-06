package com.envio_rapido_api.envio_rapido_api.dto;

import com.envio_rapido_api.envio_rapido_api.model.Usuario;

public class UsuarioRequestDTO {
    private String nomeUsuario;
    private String senha;

    public String getNomeUsuario() {
        return nomeUsuario;
    }

    public void setNomeUsuario(String nomeUsuario) {
        this.nomeUsuario = nomeUsuario;
    }

    public String getSenha() {
        return senha;
    }

    public void setSenha(String senha) {
        this.senha = senha;
    }

    public Usuario toEntity() {
        Usuario usuario = new Usuario();
        usuario.setNomeUsuario(this.nomeUsuario);
        usuario.setSenhaUsuario(this.senha);
        return usuario;
    }
}
