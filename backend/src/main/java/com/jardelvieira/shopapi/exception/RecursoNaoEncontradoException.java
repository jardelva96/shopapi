package com.jardelvieira.shopapi.exception;

/**
 * Exceção lançada quando uma entidade é buscada por ID mas não existe.
 *
 * Estende RuntimeException → é uma "unchecked exception":
 *   - não precisa ser declarada com "throws"
 *   - é tratada centralizadamente no GlobalExceptionHandler
 *
 * Quem captura essa exceção responde HTTP 404 ao cliente.
 */
public class RecursoNaoEncontradoException extends RuntimeException {

    public RecursoNaoEncontradoException(String mensagem) {
        super(mensagem);
    }
}
