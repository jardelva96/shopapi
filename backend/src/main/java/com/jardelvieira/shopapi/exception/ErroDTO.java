package com.jardelvieira.shopapi.exception;

import lombok.AllArgsConstructor;
import lombok.Data;

import java.time.LocalDateTime;

/**
 * Formato padrão de resposta de erro.
 *
 * Toda exceção tratada no GlobalExceptionHandler retorna este JSON:
 * {
 *   "status": 404,
 *   "mensagem": "Produto não encontrado: 99",
 *   "timestamp": "2025-06-01T10:30:00"
 * }
 *
 * Padronizar a resposta de erro facilita MUITO o tratamento no frontend.
 */
@Data
@AllArgsConstructor
public class ErroDTO {
    private int status;
    private String mensagem;
    private LocalDateTime timestamp;
}
