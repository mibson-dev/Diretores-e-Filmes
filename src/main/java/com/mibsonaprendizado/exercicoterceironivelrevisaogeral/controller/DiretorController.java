package com.mibsonaprendizado.exercicoterceironivelrevisaogeral.controller;

import com.mibsonaprendizado.exercicoterceironivelrevisaogeral.DTOs.DiretorRequestDTO;
import com.mibsonaprendizado.exercicoterceironivelrevisaogeral.DTOs.DiretorResponseDTO;
import com.mibsonaprendizado.exercicoterceironivelrevisaogeral.services.DiretorService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/diretores")
public class DiretorController {

    @Autowired
    private DiretorService diretorService;

    @GetMapping
    public List<DiretorResponseDTO> listarDiretores() {
       return  diretorService.listarDiretores();
    }

    @GetMapping("/{id}")
    public ResponseEntity<DiretorResponseDTO> buscarDiretorPorId (@PathVariable Long id) {

        return ResponseEntity.ok().body(diretorService.buscarPorId(id));
    }

    @PostMapping
    public ResponseEntity<DiretorResponseDTO> cadastrarDiretor (@RequestBody DiretorRequestDTO diretorRequestDTO) {

        return ResponseEntity.ok().body(diretorService.cadastrarDiretor(diretorRequestDTO));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<DiretorResponseDTO> deletarDiretorPorId (@PathVariable Long id) {
        diretorService.deletarDiretor(id);
        return ResponseEntity.status(204).build();
    }
}
