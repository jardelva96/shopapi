package com.jardelvieira.shopapi.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

/**
 * DTO de Categoria — usado em POST/PUT /api/categorias
 *
 * Mantém apenas os campos editáveis pelo usuário.
 * id, criadoEm e produtos são gerenciados pelo backend.
 */
@Data
@NoArgsConstructor
@AllArgsConstructor
public class CategoriaDTO {

    @NotBlank(message = "Nome é obrigatório")
    @Size(min = 2, max = 100, message = "Nome deve ter entre 2 e 100 caracteres")
    private String nome;

    private String descricao;
}
