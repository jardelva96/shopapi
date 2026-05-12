package com.jardelvieira.shopapi.dto;

import jakarta.validation.constraints.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.math.BigDecimal;

/**
 * ╔══════════════════════════════════════════════════════════════════╗
 * ║  ProdutoDTO  (Data Transfer Object)                              ║
 * ║                                                                  ║
 * ║  Por que usar DTOs em vez da entidade direto?                    ║
 * ║   1. Segurança: o cliente não vê campos internos (id, datas)     ║
 * ║   2. Validação: anotações @NotBlank, @Min só na borda da API     ║
 * ║   3. Desacoplamento: mudar a entidade não quebra a API           ║
 * ║                                                                  ║
 * ║  Este DTO é usado tanto na CRIAÇÃO quanto na ATUALIZAÇÃO         ║
 * ║  de produtos (POST e PUT).                                       ║
 * ╚══════════════════════════════════════════════════════════════════╝
 */
@Data
@NoArgsConstructor
@AllArgsConstructor
public class ProdutoDTO {

    /**
     * Nome obrigatório, entre 2 e 200 caracteres.
     *
     * @NotBlank → não pode ser nulo, vazio nem apenas espaços
     * @Size     → controla o tamanho mínimo e máximo
     */
    @NotBlank(message = "Nome é obrigatório")
    @Size(min = 2, max = 200, message = "Nome deve ter entre 2 e 200 caracteres")
    private String nome;

    /** Descrição é opcional. */
    private String descricao;

    /**
     * Preço obrigatório e maior que zero.
     *
     * @DecimalMin → valor mínimo aceito (com casas decimais)
     */
    @NotNull(message = "Preço é obrigatório")
    @DecimalMin(value = "0.01", message = "Preço deve ser maior que zero")
    private BigDecimal preco;

    /** Estoque obrigatório, nunca negativo. */
    @NotNull(message = "Estoque é obrigatório")
    @Min(value = 0, message = "Estoque não pode ser negativo")
    private Integer estoque;

    /** ID da categoria — opcional (produto pode ficar "sem categoria"). */
    private Long categoriaId;
}
