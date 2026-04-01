package com.ebac.listanomes.dto;

public class ApiResponse {

    private String mensagem;
    private long quantidadeAfetada;

    public ApiResponse(String mensagem, long quantidadeAfetada) {
        this.mensagem = mensagem;
        this.quantidadeAfetada = quantidadeAfetada;
    }

    public String getMensagem() {
        return mensagem;
    }

    public void setMensagem(String mensagem) {
        this.mensagem = mensagem;
    }

    public long getQuantidadeAfetada() {
        return quantidadeAfetada;
    }

    public void setQuantidadeAfetada(long quantidadeAfetada) {
        this.quantidadeAfetada = quantidadeAfetada;
    }
}
