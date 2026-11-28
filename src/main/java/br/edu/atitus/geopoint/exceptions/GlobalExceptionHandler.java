package br.edu.atitus.geopoint.exceptions;

import org.springframework.http.ResponseEntity;
import org.springframework.http.converter.HttpMessageNotReadableException;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;
import org.springframework.web.method.annotation.MethodArgumentTypeMismatchException;

@RestControllerAdvice
public class GlobalExceptionHandler {

    // Erro 400: dados inválidos ou nome duplicado
    @ExceptionHandler(BadRequestException.class)
    public ResponseEntity<ErrorResponse> handleBadRequest(BadRequestException ex) {
        ErrorResponse erro = new ErrorResponse(400, ex.getMessage());
        return ResponseEntity.status(400).body(erro);
    }

    // Erro 404: ponto não encontrado
    @ExceptionHandler(NotFoundException.class)
    public ResponseEntity<ErrorResponse> handleNotFound(NotFoundException ex) {
        ErrorResponse erro = new ErrorResponse(404, ex.getMessage());
        return ResponseEntity.status(404).body(erro);
    }

    // Erro 400: JSON mal formatado ou com campo de tipo errado
    @ExceptionHandler(HttpMessageNotReadableException.class)
    public ResponseEntity<ErrorResponse> handleJsonInvalido(HttpMessageNotReadableException ex) {
        ErrorResponse erro = new ErrorResponse(400, "Corpo da requisição inválido ou mal formatado");
        return ResponseEntity.status(400).body(erro);
    }

    // Erro 400: id que não é um UUID válido na URL
    @ExceptionHandler(MethodArgumentTypeMismatchException.class)
    public ResponseEntity<ErrorResponse> handleIdInvalido(MethodArgumentTypeMismatchException ex) {
        ErrorResponse erro = new ErrorResponse(400, "O id informado não é um UUID válido");
        return ResponseEntity.status(400).body(erro);
    }

    // Erro 500: qualquer outro erro inesperado
    @ExceptionHandler(Exception.class)
    public ResponseEntity<ErrorResponse> handleErroGeral(Exception ex) {
        ErrorResponse erro = new ErrorResponse(500, "Erro interno inesperado");
        return ResponseEntity.status(500).body(erro);
    }
}