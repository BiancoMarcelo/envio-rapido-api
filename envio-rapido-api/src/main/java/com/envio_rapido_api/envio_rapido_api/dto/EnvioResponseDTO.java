package com.envio_rapido_api.envio_rapido_api.dto;

public class EnvioResponseDTO {

    private Long id;
    private String nomeRemetente;
    private String cepOrigem;
    private String cepDestino;
    private double larguraCaixa;
    private double alturaCaixa;
    private double comprimentoCaixa;

    public EnvioResponseDTO(Long id, String nomeRemetente, String cepOrigem, String cepDestino,
                            double larguraCaixa, double alturaCaixa, double comprimentoCaixa) {
        this.id = id;
        this.nomeRemetente = nomeRemetente;
        this.cepOrigem = cepOrigem;
        this.cepDestino = cepDestino;
        this.larguraCaixa = larguraCaixa;
        this.alturaCaixa = alturaCaixa;
        this.comprimentoCaixa = comprimentoCaixa;
    }

    public EnvioResponseDTO() {

    }

    public Long getId() { return id; }
    public String getNomeRemetente() { return nomeRemetente; }
    public String getCepOrigem() { return cepOrigem; }
    public String getCepDestino() { return cepDestino; }
    public double getLarguraCaixa() { return larguraCaixa; }
    public double getAlturaCaixa() { return alturaCaixa; }
    public double getComprimentoCaixa() { return comprimentoCaixa; }

    public void setId(Long id) {
        this.id = id;
    }

    public void setNomeRemetente(String nomeRemetente) {
        this.nomeRemetente = nomeRemetente;
    }

    public void setCepOrigem(String cepOrigem) {
        this.cepOrigem = cepOrigem;
    }

    public void setCepDestino(String cepDestino) {
        this.cepDestino = cepDestino;
    }

    public void setLarguraCaixa(double larguraCaixa) {
        this.larguraCaixa = larguraCaixa;
    }

    public void setAlturaCaixa(double alturaCaixa) {
        this.alturaCaixa = alturaCaixa;
    }

    public void setComprimentoCaixa(double comprimentoCaixa) {
        this.comprimentoCaixa = comprimentoCaixa;
    }
}
