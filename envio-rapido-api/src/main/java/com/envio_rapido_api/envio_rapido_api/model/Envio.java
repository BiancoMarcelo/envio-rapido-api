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
    private Double larguraCaixa;
    private Double alturaCaixa;
    private Double comprimentoCaixa;
    private Double valorPAC;
    private Integer prazoPAC;
    private Double valorSEDEX;
    private Integer prazoSEDEX;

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

    public Double getLarguraCaixa() {
        return larguraCaixa;
    }

    public void setLarguraCaixa(Double larguraCaixa) {
        this.larguraCaixa = larguraCaixa;
    }

    public Double getAlturaCaixa() {
        return alturaCaixa;
    }

    public void setAlturaCaixa(Double alturaCaixa) {
        this.alturaCaixa = alturaCaixa;
    }

    public Double getComprimentoCaixa() {
        return comprimentoCaixa;
    }

    public void setComprimentoCaixa(Double comprimentoCaixa) {
        this.comprimentoCaixa = comprimentoCaixa;
    }

    public Double getValorPAC() {
        return valorPAC;
    }

    public void setValorPAC(Double valorPAC) {
        this.valorPAC = valorPAC;
    }

    public Integer getPrazoPAC() {
        return prazoPAC;
    }

    public void setPrazoPAC(Integer prazoPAC) {
        this.prazoPAC = prazoPAC;
    }

    public Double getValorSEDEX() {
        return valorSEDEX;
    }

    public void setValorSEDEX(Double valorSEDEX) {
        this.valorSEDEX = valorSEDEX;
    }

    public Integer getPrazoSEDEX() {
        return prazoSEDEX;
    }

    public void setPrazoSEDEX(Integer prazoSEDEX) {
        this.prazoSEDEX = prazoSEDEX;
    }
}


