package com.envio_rapido_api.envio_rapido_api.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;

public class EnvioRequestDTO {

    @NotBlank(message = "O nome do remetente é obrigatório")
    private String nomeRemetente;

    private String endereco;

    @NotBlank(message = "O CEP de origem é obrigatório")
    private String cepOrigem;

    @NotBlank(message = "O CEP de destino é obrigatório")
    private String cepDestino;

    @NotNull(message = "A largura da caixa é obrigatório")
    private Double larguraCaixa;

    @NotNull(message = "A altura da caixa é obrigatória")
    private Double alturaCaixa;

    @NotNull(message = "O comprimento da caixa é obrigatório")
    private Double comprimentoCaixa;

    public String getNomeRemetente() { return nomeRemetente; }
    public void setNomeRemetente(String nomeRemetente) { this.nomeRemetente = nomeRemetente; }

    public String getEndereco() { return endereco; }
    public void setEndereco(String endereco) { this.endereco = endereco; }

    public String getCepOrigem() { return cepOrigem; }
    public void setCepOrigem(String cepOrigem) { this.cepOrigem = cepOrigem; }

    public String getCepDestino() { return cepDestino; }
    public void setCepDestino(String cepDestino) { this.cepDestino = cepDestino; }

    public Double getLarguraCaixa() { return larguraCaixa; }
    public void setLarguraCaixa(Double larguraCaixa) { this.larguraCaixa = larguraCaixa; }

    public Double getAlturaCaixa() { return alturaCaixa; }
    public void setAlturaCaixa(Double alturaCaixa) { this.alturaCaixa = alturaCaixa; }

    public Double getComprimentoCaixa() { return comprimentoCaixa; }
    public void setComprimentoCaixa(Double comprimentoCaixa) { this.comprimentoCaixa = comprimentoCaixa; }
}
