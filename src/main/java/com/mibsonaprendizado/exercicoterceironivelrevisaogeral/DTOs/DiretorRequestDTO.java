package com.mibsonaprendizado.exercicoterceironivelrevisaogeral.DTOs;

public class DiretorRequestDTO {

    private String nome;
    private String nacionalidade;

    public DiretorRequestDTO() {
    }

    public DiretorRequestDTO(String nome, String nacionalidade) {
        this.nome = nome;
        this.nacionalidade = nacionalidade;
    }

    public String getNome() {
        return nome;
    }

    public void setNome(String nome) {
        this.nome = nome;
    }

    public String getNacionalidade() {
        return nacionalidade;
    }

    public void setNacionalidade(String nacionalidade) {
        this.nacionalidade = nacionalidade;
    }
}
