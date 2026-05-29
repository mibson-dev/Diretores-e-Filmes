package com.mibsonaprendizado.exercicoterceironivelrevisaogeral.DTOs;

public class FilmeResponseDTO {

    private Long id;
    private String Titulo;
    private int anoDoLancamento;
    private String genero;
    private String diretor;

    public FilmeResponseDTO() {
    }

    public FilmeResponseDTO(Long id, String titulo, int anoDoLancamento, String genero, String diretor) {
        this.id = id;
        Titulo = titulo;
        this.anoDoLancamento = anoDoLancamento;
        this.genero = genero;
        this.diretor = diretor;
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getTitulo() {
        return Titulo;
    }

    public void setTitulo(String titulo) {
        Titulo = titulo;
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

    public String getDiretor() {
        return diretor;
    }

    public void setDiretor(String diretor) {
        this.diretor = diretor;
    }
}
