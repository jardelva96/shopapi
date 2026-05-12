package com.jardelvieira.shopapi.exception;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.FieldError;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

import java.time.LocalDateTime;
import java.util.HashMap;
import java.util.Map;

/**
 * ╔══════════════════════════════════════════════════════════════════╗
 * ║  GlobalExceptionHandler                                          ║
 * ║                                                                  ║
 * ║  Centraliza o tratamento de TODAS as exceções da API.            ║
 * ║                                                                  ║
 * ║  Sem isso, o Spring devolve respostas feias ao cliente (ex.:     ║
 * ║  uma stack trace inteira). Com @RestControllerAdvice, capturamos ║
 * ║  cada tipo de erro e retornamos uma resposta padronizada.        ║
 * ║                                                                  ║
 * ║  Mapeamento adotado:                                             ║
 * ║   RecursoNaoEncontradoException  → 404 Not Found                 ║
 * ║   MethodArgumentNotValidException → 400 Bad Request (validação)  ║
 * ║   RegraDeNegocioException        → 422 Unprocessable Entity      ║
 * ║   Exception (genérica)           → 500 Internal Server Error     ║
 * ╚══════════════════════════════════════════════════════════════════╝
 */
@RestControllerAdvice
public class GlobalExceptionHandler {

    /** Recurso não encontrado → 404. */
    @ExceptionHandler(RecursoNaoEncontradoException.class)
    public ResponseEntity<ErroDTO> handleNaoEncontrado(RecursoNaoEncontradoException ex) {
        ErroDTO erro = new ErroDTO(
                HttpStatus.NOT_FOUND.value(),
                ex.getMessage(),
                LocalDateTime.now());
        return ResponseEntity.status(HttpStatus.NOT_FOUND).body(erro);
    }

    /** Regra de negócio violada → 422. */
    @ExceptionHandler(RegraDeNegocioException.class)
    public ResponseEntity<ErroDTO> handleRegraDeNegocio(RegraDeNegocioException ex) {
        ErroDTO erro = new ErroDTO(
                HttpStatus.UNPROCESSABLE_ENTITY.value(),
                ex.getMessage(),
                LocalDateTime.now());
        return ResponseEntity.status(HttpStatus.UNPROCESSABLE_ENTITY).body(erro);
    }

    /**
     * Erros de @Valid nos DTOs → 400 com mapa campo→mensagem.
     *
     * Resposta exemplo:
     * { "nome": "Nome é obrigatório", "preco": "Preço deve ser maior que zero" }
     */
    @ExceptionHandler(MethodArgumentNotValidException.class)
    public ResponseEntity<Map<String, String>> handleValidacao(MethodArgumentNotValidException ex) {
        Map<String, String> erros = new HashMap<>();
        ex.getBindingResult().getAllErrors().forEach(error -> {
            String campo = ((FieldError) error).getField();
            String msg = error.getDefaultMessage();
            erros.put(campo, msg);
        });
        return ResponseEntity.badRequest().body(erros);
    }

    /**
     * Qualquer outra exceção não prevista → 500.
     *
     * Em produção é importante NUNCA expor a mensagem original
     * ao cliente (pode vazar info sensível). Aqui logamos no
     * console e retornamos uma mensagem genérica.
     */
    @ExceptionHandler(Exception.class)
    public ResponseEntity<ErroDTO> handleGenerico(Exception ex) {
        ex.printStackTrace();
        ErroDTO erro = new ErroDTO(
                HttpStatus.INTERNAL_SERVER_ERROR.value(),
                "Erro interno do servidor. Tente novamente.",
                LocalDateTime.now());
        return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body(erro);
    }
}
