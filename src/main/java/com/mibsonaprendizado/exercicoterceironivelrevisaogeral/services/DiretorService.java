package com.mibsonaprendizado.exercicoterceironivelrevisaogeral.services;

import com.mibsonaprendizado.exercicoterceironivelrevisaogeral.DTOs.DiretorRequestDTO;
import com.mibsonaprendizado.exercicoterceironivelrevisaogeral.DTOs.DiretorResponseDTO;
import com.mibsonaprendizado.exercicoterceironivelrevisaogeral.model.Diretor;
import com.mibsonaprendizado.exercicoterceironivelrevisaogeral.exceptions.DiretorNaoEncontradoException;
import com.mibsonaprendizado.exercicoterceironivelrevisaogeral.repositories.DiretorRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;

@Service
public class DiretorService {

    @Autowired
    private DiretorRepository diretorRepository;

    public List<DiretorResponseDTO> listarDiretores () {
        List<Diretor> diretores = diretorRepository.findAll();
        List<DiretorResponseDTO> responseDTOS = new ArrayList<>();

        for (Diretor diretor : diretores) {

            DiretorResponseDTO diretorResponseDTO = new DiretorResponseDTO();
            diretorResponseDTO.setId(diretor.getId());
            diretorResponseDTO.setNome(diretor.getNome());
            diretorResponseDTO.setNacionalidade(diretor.getNacionalidade());
            responseDTOS.add(diretorResponseDTO);
        }
        return responseDTOS;
    }

    public DiretorResponseDTO buscarPorId (Long id) {
        Diretor diretorEncontrado = diretorRepository.findById(id)
                .orElseThrow(() -> new DiretorNaoEncontradoException("Diretor não encontrado"));

        DiretorResponseDTO diretorResponseDTO = new DiretorResponseDTO();
        diretorResponseDTO.setId(diretorEncontrado.getId());
        diretorResponseDTO.setNome(diretorEncontrado.getNome());
        diretorResponseDTO.setNacionalidade(diretorEncontrado.getNacionalidade());
        return diretorResponseDTO;
    }

    public DiretorResponseDTO cadastrarDiretor (DiretorRequestDTO diretorRequestDTO) {
        Diretor diretor = new Diretor();
        diretor.setNome(diretorRequestDTO.getNome());
        diretor.setNacionalidade(diretorRequestDTO.getNacionalidade());

        Diretor diretorSalvo = diretorRepository.save(diretor);

        DiretorResponseDTO diretorResponseDTO = new DiretorResponseDTO();
        diretorResponseDTO.setId(diretorSalvo.getId());
        diretorResponseDTO.setNome(diretorSalvo.getNome());
        diretorResponseDTO.setNacionalidade(diretorSalvo.getNacionalidade());

        return diretorResponseDTO;

    }

    public void deletarDiretor (Long id) {
        diretorRepository.deleteById(id);
    }

}
