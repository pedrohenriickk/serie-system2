package com.example.seriesystem1.services;

import com.example.seriesystem1.DTOs.SerieDTO;
import com.example.seriesystem1.entities.Serie;
import com.example.seriesystem1.repositories.SerieRepository;
import org.springframework.stereotype.Service;

import java.time.LocalDate;
import java.util.List;
import java.util.Optional;

@Service
public class SerieServices {

    private final SerieRepository serieRepository;

    public SerieServices(SerieRepository serieRepository) {
        this.serieRepository = serieRepository;
    }

    public void adicionarSerie(SerieDTO request) {
        Serie serie = new Serie();
        serie.setNome(request.getNome());
        serie.setGenero(request.getGenero());
        serie.setDtLancamento(
                request.getDtLancamento() != null ? request.getDtLancamento() : LocalDate.now()
        );
        serieRepository.save(serie);
    }

    public List<SerieDTO> mostrarSerie() {
        return serieRepository.findAll().stream()
                .map(serie -> new SerieDTO(serie.getNome(), serie.getDtLancamento(), serie.getGenero()))
                .toList();
    }

    public String deletar(long id) {
        Optional<Serie> serie = serieRepository.findById(id);
        if (serie.isEmpty()) {
            return "Série não existe";
        }
        serieRepository.deleteById(id);
        return "Série excluída";
    }
}
