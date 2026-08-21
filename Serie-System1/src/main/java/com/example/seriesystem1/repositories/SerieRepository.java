package com.example.seriesystem1.repositories;


import com.example.seriesystem1.entities.Serie;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface SerieRepository extends JpaRepository<Serie, Long> {
    Serie findByNome(String nome);
}
