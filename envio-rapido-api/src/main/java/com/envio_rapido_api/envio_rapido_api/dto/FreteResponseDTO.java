package com.envio_rapido_api.envio_rapido_api.dto;


import com.fasterxml.jackson.annotation.JsonInclude;

public class FreteResponseDTO {

    private String nomeRemetente;
    private String cepOrigem;
    private String cepDestino;
    private FreteInfo frete;
    private String mensagem;

    @JsonInclude(JsonInclude.Include.NON_NULL)
    public static class FreteInfo {
        private Object valorPAC;
        private Object prazoPAC;
        private Object valorSEDEX;
        private Object prazoSEDEX;

        public Object getValorPAC() {
            return valorPAC;
        }

        public void setValorPAC(Object valorPAC) {
            this.valorPAC = valorPAC;
        }

        public Object getPrazoPAC() {
            return prazoPAC;
        }

        public void setPrazoPAC(Object prazoPAC) {
            this.prazoPAC = prazoPAC;
        }

        public Object getValorSEDEX() {
            return valorSEDEX;
        }

        public void setValorSEDEX(Object valorSEDEX) {
            this.valorSEDEX = valorSEDEX;
        }

        public Object getPrazoSEDEX() {
            return prazoSEDEX;
        }

        public void setPrazoSEDEX(Object prazoSEDEX) {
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
