package com.ebac.listanomes.dto;

import jakarta.validation.constraints.NotBlank;

public class CreateNomeRequest {

    @NotBlank(message = "O nome é obrigatório.")
    private String nome;

    public String getNome() {
        return nome;
    }

    public void setNome(String nome) {
        this.nome = nome;
    }
}
