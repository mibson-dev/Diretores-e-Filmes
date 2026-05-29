package com.mibsonaprendizado.exercicoterceironivelrevisaogeral.DTOs;

import com.mibsonaprendizado.exercicoterceironivelrevisaogeral.model.Diretor;

public class FilmeRequestDTO {

    private String titulo;
    private int anoDoLancamento;
    private String genero;
    private Diretor diretor;


    public FilmeRequestDTO() {
    }

    public FilmeRequestDTO(String titulo, int anoDoLancamento, String genero, Diretor diretor) {
        this.titulo = titulo;
        this.anoDoLancamento = anoDoLancamento;
        this.genero = genero;
        this.diretor = diretor;
    }

    public String getTitulo() {
        return titulo;
    }

    public void setTitulo(String titulo) {
        this.titulo = titulo;
    }

    public int getAnoDoLancamento() {
        return anoDoLancamento;
    }

    public void setAnoDoLancamento(int anoDoLancamento) {
        this.anoDoLancamento = anoDoLancamento;
    }

    public String getGenero() {
        return genero;
    }

    public void setGenero(String genero) {
        this.genero = genero;
    }

    public Diretor getDiretor() {
        return diretor;
    }

    public void setDiretor(Diretor diretor) {
        this.diretor = diretor;
    }
}
