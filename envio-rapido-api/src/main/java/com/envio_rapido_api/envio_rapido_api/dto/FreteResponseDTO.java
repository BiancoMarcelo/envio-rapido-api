package com.envio_rapido_api.envio_rapido_api.dto;



public class FreteResponseDTO {

    private String nomeRemetente;
    private String cepOrigem;
    private String cepDestino;
    private FreteInfo frete;
    private String mensagem;

    public static class FreteInfo {
        private Double valorPAC;
        private Integer prazoPAC;
        private Double valorSEDEX;
        private Integer prazoSEDEX;
        private String erroPAC;
        private String erroSEDEX;

        public String getErroPAC() {
            return erroPAC;
        }

        public void setErroPAC(String erroPAC) {
            this.erroPAC = erroPAC;
        }

        public String getErroSEDEX() {
            return erroSEDEX;
        }

        public void setErroSEDEX(String erroSEDEX) {
            this.erroSEDEX = erroSEDEX;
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

    public String getNomeRemetente() {
        return nomeRemetente;
    }

    public void setNomeRemetente(String nomeRemetente) {
        this.nomeRemetente = nomeRemetente;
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

    public String getMensagem() {
        return mensagem;
    }

    public void setMensagem(String mensagem) {
        this.mensagem = mensagem;
    }

    public FreteInfo getFrete() {
        return frete;
    }

    public void setFrete(FreteInfo frete) {
        this.frete = frete;
    }
}
