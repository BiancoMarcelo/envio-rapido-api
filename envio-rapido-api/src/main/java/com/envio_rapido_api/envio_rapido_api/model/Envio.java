package com.envio_rapido_api.envio_rapido_api.model;

import jakarta.persistence.*;

import java.util.HashSet;
import java.util.Set;

@Entity
public class Envio {



    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    private String nomeRemetente;
    private String endereco;
    private String cepOrigem;
    private String cepDestino;
    private double larguraCaixa;
    private double alturaCaixa;
    private double comprimentoCaixa;

    public Envio() {

    }

    @ManyToOne
    @JoinColumn(name = "usuario_id", nullable = false)
    private Usuario usuario;

    public Usuario getUsuario() {
        return usuario;
    }

    public void setUsuario(Usuario usuario) {
        this.usuario = usuario;
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getNomeRemetente() {
        return nomeRemetente;
    }

    public void setNomeRemetente(String nomeRemetente) {
        this.nomeRemetente = nomeRemetente;
    }

    public String getEndereco() {
        return endereco;
    }

    public void setEndereco(String endereco) {
        this.endereco = endereco;
    }

    public String getCepOrigem() {
        return cepOrigem;
    }

    public void setCepOrigem(String cepOrigem) {
        this.cepOrigem = cepOrigem;
    }

    public String getCepDestino() {
        return cepDestino;
    }

    public void setCepDestino(String cepDestino) {
        this.cepDestino = cepDestino;
    }

    public double getLarguraCaixa() {
        return larguraCaixa;
    }

    public void setLarguraCaixa(double larguraCaixa) {
        this.larguraCaixa = larguraCaixa;
    }

    public double getAlturaCaixa() {
        return alturaCaixa;
    }

    public void setAlturaCaixa(double alturaCaixa) {
        this.alturaCaixa = alturaCaixa;
    }

    public double getComprimentoCaixa() {
        return comprimentoCaixa;
    }

    public void setComprimentoCaixa(double comprimentoCaixa) {
        this.comprimentoCaixa = comprimentoCaixa;
    }


}


