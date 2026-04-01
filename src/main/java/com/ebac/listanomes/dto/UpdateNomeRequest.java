package com.ebac.listanomes.dto;

import jakarta.validation.constraints.NotBlank;

public class UpdateNomeRequest {

    @NotBlank(message = "O nome atual é obrigatório.")
    private String nomeAtual;

    @NotBlank(message = "O novo nome é obrigatório.")
    private String novoNome;

    public String getNomeAtual() {
        return nomeAtual;
    }

    public void setNomeAtual(String nomeAtual) {
        this.nomeAtual = nomeAtual;
    }

    public String getNovoNome() {
        return novoNome;
    }

    public void setNovoNome(String novoNome) {
        this.novoNome = novoNome;
    }
}
