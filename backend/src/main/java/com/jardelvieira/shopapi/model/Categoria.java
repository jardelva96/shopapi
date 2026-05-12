package com.jardelvieira.shopapi.model;

import com.fasterxml.jackson.annotation.JsonIgnore;
import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

/**
 * ╔══════════════════════════════════════════════════════════════════╗
 * ║  Categoria — Entidade JPA                                        ║
 * ║                                                                  ║
 * ║  Representa a tabela "categorias" no PostgreSQL.                 ║
 * ║  Uma Categoria pode ter MUITOS produtos (OneToMany).             ║
 * ║                                                                  ║
 * ║  Anotações importantes:                                          ║
 * ║   @Entity   → JPA: esta classe é uma tabela                      ║
 * ║   @Table    → nome da tabela no banco                            ║
 * ║   @Id       → marca a chave primária                             ║
 * ║   @Column   → configura cada coluna (tamanho, nulabilidade...)   ║
 * ╚══════════════════════════════════════════════════════════════════╝
 */
@Data                       // Lombok: gera getters, setters, toString, equals, hashCode
@NoArgsConstructor          // Lombok: construtor vazio (exigido pelo JPA)
@AllArgsConstructor         // Lombok: construtor com todos os campos
@Entity
@Table(name = "categorias")
public class Categoria {

    /** Chave primária — gerada automaticamente pelo Postgres (BIGSERIAL). */
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    /** Nome da categoria. Único e obrigatório. */
    @Column(nullable = false, unique = true, length = 100)
    private String nome;

    /** Texto livre descrevendo a categoria. */
    @Column(columnDefinition = "TEXT")
    private String descricao;

    /** Soft-delete: ao "remover" uma categoria, marcamos ativo=false. */
    @Column(nullable = false)
    private Boolean ativo = true;

    /** Auditoria automática — preenchido na criação. */
    @Column(name = "criado_em", nullable = false, updatable = false)
    private LocalDateTime criadoEm;

    /**
     * Lista dos produtos desta categoria.
     *
     * mappedBy="categoria" → o relacionamento é controlado pelo
     *                       campo "categoria" da classe Produto.
     * @JsonIgnore → evita loop infinito quando a API serializa em JSON:
     *               Categoria → Produtos → Categoria → ...
     */
    @OneToMany(mappedBy = "categoria", fetch = FetchType.LAZY)
    @JsonIgnore
    private List<Produto> produtos = new ArrayList<>();

    /**
     * @PrePersist: callback executado pelo JPA ANTES do INSERT.
     * Aqui aproveitamos para registrar a data de criação.
     */
    @PrePersist
    protected void onCreate() {
        this.criadoEm = LocalDateTime.now();
        if (this.ativo == null) this.ativo = true;
    }
}
