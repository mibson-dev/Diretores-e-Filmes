package com.mibsonaprendizado.exercicoterceironivelrevisaogeral.model;

import jakarta.persistence.*;

@Entity
@Table
public class Filme {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    private String titulo;
    private int anoDoLancamento;
    private String genero;

    @ManyToOne
    private Diretor diretor;

    public Filme() {
    }

    public Filme(Long id, String titulo, int anoDoLancamento, String genero, Diretor diretor) {
        this.id = id;
        this.titulo = titulo;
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
