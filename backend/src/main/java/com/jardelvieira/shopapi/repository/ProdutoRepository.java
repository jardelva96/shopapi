package com.jardelvieira.shopapi.repository;

import com.jardelvieira.shopapi.model.Produto;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

/**
 * ╔══════════════════════════════════════════════════════════════════╗
 * ║  ProdutoRepository — camada de acesso ao banco                   ║
 * ║                                                                  ║
 * ║  Note que é uma INTERFACE, não uma classe.                       ║
 * ║  O Spring Data gera a implementação em tempo de execução.        ║
 * ║                                                                  ║
 * ║  Métodos herdados de JpaRepository (já prontos para uso):        ║
 * ║   - findAll()                → todos os registros                ║
 * ║   - findById(id)             → buscar por chave                  ║
 * ║   - save(entidade)           → INSERT ou UPDATE                  ║
 * ║   - delete(entidade)         → DELETE físico                     ║
 * ║   - count()                  → contagem                          ║
 * ║   - existsById(id)           → boolean rápido                    ║
 * ║                                                                  ║
 * ║  Métodos customizados: basta seguir a convenção de nome do       ║
 * ║  Spring (findBy<Campo><Operador>) que ele gera o SQL.            ║
 * ╚══════════════════════════════════════════════════════════════════╝
 */
@Repository
public interface ProdutoRepository extends JpaRepository<Produto, Long> {

    /**
     * SELECT * FROM produtos WHERE ativo = true
     * Usado nas listagens públicas — só mostra produtos não-removidos.
     */
    List<Produto> findByAtivoTrue();

    /**
     * SELECT * FROM produtos WHERE LOWER(nome) LIKE LOWER('%termo%')
     * Busca case-insensitive contendo o termo no nome.
     */
    List<Produto> findByNomeContainingIgnoreCase(String nome);

    /**
     * SELECT * FROM produtos WHERE categoria_id = ?
     */
    List<Produto> findByCategoriaId(Long categoriaId);
}
