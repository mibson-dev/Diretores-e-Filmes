package com.mibsonaprendizado.exercicoterceironivelrevisaogeral.exceptions;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.ControllerAdvice;
import org.springframework.web.bind.annotation.ExceptionHandler;

import java.time.LocalDateTime;

@ControllerAdvice
public class GlobalExceptionHandles {

    @ExceptionHandler(Exception.class)
    public ResponseEntity<ErroResponse> handleGenericException(Exception e) {
        ErroResponse erro = new ErroResponse(500, "Erro interno no servidor.", LocalDateTime.now());
        return ResponseEntity.status(500).body(erro);
    }

    @ExceptionHandler(DiretorNaoEncontradoException.class)
    public ResponseEntity<ErroResponse> handleDiretorNotFound(DiretorNaoEncontradoException e) {
        ErroResponse erro = new ErroResponse(404, "Diretor Não encontrado.", LocalDateTime.now());
        return ResponseEntity.status(404).body(erro);
    }

    @ExceptionHandler(FilmeNaoEncontradoException.class)
    public ResponseEntity<ErroResponse> handleMovieNotFound(FilmeNaoEncontradoException e) {
        ErroResponse erro = new ErroResponse(404, "Filme não encontrado.", LocalDateTime.now());
        return ResponseEntity.status(404).body(erro);
    }

}
