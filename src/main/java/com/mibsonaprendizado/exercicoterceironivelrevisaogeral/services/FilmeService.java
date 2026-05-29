package com.mibsonaprendizado.exercicoterceironivelrevisaogeral.services;

import com.mibsonaprendizado.exercicoterceironivelrevisaogeral.DTOs.FilmeRequestDTO;
import com.mibsonaprendizado.exercicoterceironivelrevisaogeral.DTOs.FilmeResponseDTO;
import com.mibsonaprendizado.exercicoterceironivelrevisaogeral.exceptions.DiretorNaoEncontradoException;
import com.mibsonaprendizado.exercicoterceironivelrevisaogeral.model.Diretor;
import com.mibsonaprendizado.exercicoterceironivelrevisaogeral.model.Filme;
import com.mibsonaprendizado.exercicoterceironivelrevisaogeral.exceptions.FilmeNaoEncontradoException;
import com.mibsonaprendizado.exercicoterceironivelrevisaogeral.repositories.DiretorRepository;
import com.mibsonaprendizado.exercicoterceironivelrevisaogeral.repositories.FilmeRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;

@Service
public class FilmeService {

    @Autowired
    private FilmeRepository filmeRepository;
    @Autowired
    private DiretorRepository diretorRepository;

    public List<FilmeResponseDTO> listarFilmes () {
        List<Filme> filmes = filmeRepository.findAll();
        List<FilmeResponseDTO> filmeResponseDTOS = new ArrayList<>();

        for (Filme filme : filmes) {

            FilmeResponseDTO filmeResponseDTO = new FilmeResponseDTO();
            filmeResponseDTO.setDiretor(filme.getDiretor().getNome());
            filmeResponseDTO.setId(filme.getId());
            filmeResponseDTO.setTitulo(filme.getTitulo());
            filmeResponseDTO.setGenero(filme.getGenero());
            filmeResponseDTO.setAnoDoLancamento(filme.getAnoDoLancamento());
            filmeResponseDTOS.add(filmeResponseDTO);
        }
        return filmeResponseDTOS;
    }

    public FilmeResponseDTO buscarFilmePorId (Long id) {
        Filme filmeEncontrado = filmeRepository.findById(id)
                .orElseThrow(() -> new FilmeNaoEncontradoException("Filme não encontrado"));

        FilmeResponseDTO filmeResponseDTO = new FilmeResponseDTO();

        filmeResponseDTO.setDiretor(filmeEncontrado.getDiretor().getNome());
        filmeResponseDTO.setId(filmeEncontrado.getId());
        filmeResponseDTO.setTitulo(filmeEncontrado.getTitulo());
        filmeResponseDTO.setGenero(filmeEncontrado.getGenero());
        filmeResponseDTO.setAnoDoLancamento(filmeEncontrado.getAnoDoLancamento());

        return filmeResponseDTO;
    }

    public FilmeResponseDTO cadastrarFilme (FilmeRequestDTO filmeRequestDTO) {
        Diretor diretorEncontrado = diretorRepository.findById(filmeRequestDTO.getDiretor().getId()).orElseThrow(() -> new DiretorNaoEncontradoException("Diretor não encontrado"));

        Filme filme = new Filme();
        filme.setDiretor(diretorEncontrado);
        filme.setTitulo(filmeRequestDTO.getTitulo());
        filme.setGenero(filmeRequestDTO.getGenero());
        filme.setAnoDoLancamento(filmeRequestDTO.getAnoDoLancamento());

        Filme filmeSalvo = filmeRepository.save(filme);

        FilmeResponseDTO filmeResponseDTO = new FilmeResponseDTO();

        filmeResponseDTO.setDiretor(filmeSalvo.getDiretor().getNome());
        filmeResponseDTO.setId(filmeSalvo.getId());
        filmeResponseDTO.setTitulo(filmeSalvo.getTitulo());
        filmeResponseDTO.setGenero(filmeSalvo.getGenero());
        filmeResponseDTO.setAnoDoLancamento(filmeSalvo.getAnoDoLancamento());

        return filmeResponseDTO;
    }

    public void deletarFilmePorId (Long id) {
        filmeRepository.deleteById(id);
    }
}
