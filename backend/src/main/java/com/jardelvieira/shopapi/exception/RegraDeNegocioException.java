package com.jardelvieira.shopapi.exception;

/**
 * Exceção para violações de regra de negócio.
 *
 * Exemplos:
 *  - Estoque insuficiente
 *  - Categoria duplicada
 *  - Tentar deletar uma categoria com produtos vinculados
 *
 * Respondida ao cliente com HTTP 422 (Unprocessable Entity).
 */
public class RegraDeNegocioException extends RuntimeException {

    public RegraDeNegocioException(String mensagem) {
        super(mensagem);
    }
}
