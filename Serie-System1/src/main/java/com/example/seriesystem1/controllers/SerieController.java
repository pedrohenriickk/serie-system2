package com.example.seriesystem1.controllers;

import com.example.seriesystem1.DTOs.SerieDTO;
import com.example.seriesystem1.services.SerieServices;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/serie")
public class SerieController {

    private final SerieServices serieServices;

    public SerieController(SerieServices serieServices) {
        this.serieServices = serieServices;
    }

    @PostMapping
    public ResponseEntity<?> adicionarSerie(@RequestBody SerieDTO req) {
        serieServices.adicionarSerie(req);
        return ResponseEntity.ok("Série adicionada com sucesso");
    }

    @GetMapping
    public ResponseEntity<List<SerieDTO>> mostrar() {
        return ResponseEntity.ok(serieServices.mostrarSerie());
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<String> deletar(@PathVariable long id) {
        return ResponseEntity.ok(serieServices.deletar(id));
    }
}