package com.mibsonaprendizado.exercicoterceironivelrevisaogeral.controller;

import com.mibsonaprendizado.exercicoterceironivelrevisaogeral.DTOs.FilmeRequestDTO;
import com.mibsonaprendizado.exercicoterceironivelrevisaogeral.DTOs.FilmeResponseDTO;
import com.mibsonaprendizado.exercicoterceironivelrevisaogeral.services.FilmeService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/filmes")
public class FilmeController {

    @Autowired
    private FilmeService filmeService;

    @GetMapping
    public List<FilmeResponseDTO> listarFilmes () {
        return filmeService.listarFilmes();
    }

    @GetMapping("/{id}")
    public ResponseEntity<FilmeResponseDTO> buscarFilmePorId (@PathVariable Long id) {
        return ResponseEntity.ok().body(filmeService.buscarFilmePorId(id));
    }

    @PostMapping
    public ResponseEntity<FilmeResponseDTO> cadastrarFilme (@RequestBody FilmeRequestDTO filmeRequestDTO) {
        return ResponseEntity.ok().body(filmeService.cadastrarFilme(filmeRequestDTO));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<FilmeResponseDTO> deletarFilmePorId(@PathVariable Long id) {
        filmeService.deletarFilmePorId(id);
        return ResponseEntity.status(204).build();
    }
}
