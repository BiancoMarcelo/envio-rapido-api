package com.envio_rapido_api.envio_rapido_api.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;

public class EnvioRequestDTO {

    @NotBlank(message = "O nome do remetente é obrigatório")
    private String nomeRemetente;

    @NotBlank(message = "O endereço é obrigatório")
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

    public double getLarguraCaixa() { return larguraCaixa; }
    public void setLarguraCaixa(double larguraCaixa) { this.larguraCaixa = larguraCaixa; }

    public double getAlturaCaixa() { return alturaCaixa; }
    public void setAlturaCaixa(double alturaCaixa) { this.alturaCaixa = alturaCaixa; }

    public double getComprimentoCaixa() { return comprimentoCaixa; }
    public void setComprimentoCaixa(double comprimentoCaixa) { this.comprimentoCaixa = comprimentoCaixa; }
}
