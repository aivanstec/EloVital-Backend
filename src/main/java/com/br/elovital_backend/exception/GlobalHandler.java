package com.br.elovital_backend.exception;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.FieldError;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

import java.time.LocalDateTime;
import java.util.stream.Collectors;

@RestControllerAdvice
public class GlobalHandler {

    @ExceptionHandler(MethodArgumentNotValidException.class)
    public ResponseEntity<ErroResponse> handleValidacao(MethodArgumentNotValidException ex) {
        String mensagem = ex.getBindingResult().getFieldErrors().stream().map(FieldError::getDefaultMessage).collect(Collectors.joining(", "));

        return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(new ErroResponse(HttpStatus.BAD_REQUEST.value(), "Erro de validacao", mensagem, LocalDateTime.now()));
    }

    @ExceptionHandler(RecursoException.class)
    public ResponseEntity<ErroResponse> handleNaoEncontrado(RecursoException ex) {
        return ResponseEntity.status(HttpStatus.NOT_FOUND).body(new ErroResponse(HttpStatus.NOT_FOUND.value(), "Recurso nao encontrado", ex.getMessage(), LocalDateTime.now()));
    }

    @ExceptionHandler(RegraNegocio.class)
    public ResponseEntity<ErroResponse> handleRegraNegocio(RegraNegocio ex) {
        return ResponseEntity.status(HttpStatus.valueOf(422)).body(
                new ErroResponse(422, "Regra de negocio violada", ex.getMessage(), LocalDateTime.now()));
    }

    @ExceptionHandler(CredenciaisInvalidas.class)
    public ResponseEntity<ErroResponse> handleCredenciais(CredenciaisInvalidas ex) {
        return ResponseEntity.status(HttpStatus.UNAUTHORIZED).body(new ErroResponse(HttpStatus.UNAUTHORIZED.value(), "Credenciais invalidas", ex.getMessage(), LocalDateTime.now()));
    }

    @ExceptionHandler(RuntimeException.class)
    public ResponseEntity<ErroResponse> handleRuntime(RuntimeException ex) {
        return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body(new ErroResponse(HttpStatus.INTERNAL_SERVER_ERROR.value(), "Erro interno", ex.getMessage(), LocalDateTime.now()));
    }
}