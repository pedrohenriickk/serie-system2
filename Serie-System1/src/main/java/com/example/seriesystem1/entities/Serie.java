package com.example.seriesystem1.entities;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;

import java.time.LocalDate;

@Entity
public class Serie {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private long id;
    private String nome;
    private LocalDate dtLancamento;
    private String genero;

    public Serie() {}

    public Serie(long id, String nome, LocalDate dtLancamento, String genero) {
        this.id = id;
        this.nome = nome;
        this.dtLancamento = dtLancamento;
        this.genero = genero;
    }

    public Serie(String nome, LocalDate dtLancamento, String genero) {
        this.nome = nome;
        this.dtLancamento = dtLancamento;
        this.genero = genero;
    }

    public long getId() { return id; }
    public void setId(long id) { this.id = id; }
    public String getNome() { return nome; }
    public void setNome(String nome) { this.nome = nome; }
    public LocalDate getDtLancamento() { return dtLancamento; }
    public void setDtLancamento(LocalDate dtLancamento) { this.dtLancamento = dtLancamento; }
    public String getGenero() { return genero; }
    public void setGenero(String genero) { this.genero = genero; }
}
