package com.jardelvieira.shopapi.model;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.math.BigDecimal;
import java.time.LocalDateTime;

/**
 * ╔══════════════════════════════════════════════════════════════════╗
 * ║  Produto — Entidade JPA                                          ║
 * ║                                                                  ║
 * ║  Representa a tabela "produtos" no PostgreSQL.                   ║
 * ║                                                                  ║
 * ║  Decisões importantes do modelo:                                 ║
 * ║   - preço usa BigDecimal (precisão monetária — nunca double!)    ║
 * ║   - estoque é Integer (>= 0, validado a nível de banco)          ║
 * ║   - relacionamento @ManyToOne com Categoria (LAZY por padrão)    ║
 * ║   - "ativo" implementa soft delete (não apagamos fisicamente)    ║
 * ╚══════════════════════════════════════════════════════════════════╝
 */
@Data
@NoArgsConstructor
@AllArgsConstructor
@Entity
@Table(name = "produtos")
public class Produto {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    /** Nome de exibição do produto. */
    @Column(nullable = false, length = 200)
    private String nome;

    /** Descrição longa — TEXT no Postgres (sem limite de tamanho). */
    @Column(columnDefinition = "TEXT")
    private String descricao;

    /**
     * Preço de venda.
     * IMPORTANTE: BigDecimal evita erros de arredondamento que ocorrem
     * com float/double. Em qualquer sistema financeiro/e-commerce,
     * SEMPRE use BigDecimal para valores monetários.
     */
    @Column(nullable = false, precision = 10, scale = 2)
    private BigDecimal preco;

    /** Quantidade disponível em estoque. */
    @Column(nullable = false)
    private Integer estoque;

    /** Soft delete — quando ativo=false, o produto não aparece nas listagens. */
    @Column(nullable = false)
    private Boolean ativo = true;

    /**
     * URL da imagem do produto (Capítulo 13 do livro).
     * Pode ser nula — produtos sem foto exibem um placeholder no front.
     */
    @Column(name = "imagem_url", length = 500)
    private String imagemUrl;

    /**
     * Relacionamento ManyToOne com Categoria.
     *
     * fetch = LAZY → a Categoria só é carregada quando você a acessa,
     *                economizando queries quando ela não é necessária.
     * @JoinColumn → define o nome da coluna FK no banco.
     */
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "categoria_id")
    private Categoria categoria;

    // ─────────────────────  Auditoria  ─────────────────────

    @Column(name = "criado_em", nullable = false, updatable = false)
    private LocalDateTime criadoEm;

    @Column(name = "atualizado_em")
    private LocalDateTime atualizadoEm;

    /** Callback do JPA — preenche criadoEm antes do INSERT. */
    @PrePersist
    protected void onCreate() {
        this.criadoEm = LocalDateTime.now();
        if (this.ativo == null) this.ativo = true;
    }

    /** Callback do JPA — preenche atualizadoEm antes do UPDATE. */
    @PreUpdate
    protected void onUpdate() {
        this.atualizadoEm = LocalDateTime.now();
    }
}
