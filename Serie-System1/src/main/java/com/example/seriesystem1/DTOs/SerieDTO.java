package com.example.seriesystem1.DTOs;

import java.time.LocalDate;

public class SerieDTO {
    private String nome;
    private LocalDate dtLancamento;
    private String genero;

    public SerieDTO() {}

    public SerieDTO(String nome, LocalDate dtLancamento, String genero) {
        this.nome = nome;
        this.dtLancamento = dtLancamento;
        this.genero = genero;
    }

    public SerieDTO(long id, String nome, LocalDate dtLancamento, String genero) {
    }


    public String getNome() { return nome; }
    public void setNome(String nome) { this.nome = nome; }
    public LocalDate getDtLancamento() { return dtLancamento; }
    public void setDtLancamento(LocalDate dtLancamento) { this.dtLancamento = dtLancamento; }
    public String getGenero() { return genero; }
    public void setGenero(String genero) { this.genero = genero; }
}
