package com.jardelvieira.shopapi.repository;

import com.jardelvieira.shopapi.model.Categoria;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

/**
 * Repositório de Categorias.
 *
 * Estendendo JpaRepository<Categoria, Long> já ganhamos
 * findAll, findById, save, delete, etc.
 */
@Repository
public interface CategoriaRepository extends JpaRepository<Categoria, Long> {

    /** Lista apenas categorias ativas (não excluídas). */
    List<Categoria> findByAtivoTrue();

    /** Busca por nome exato (usado para validar duplicidade). */
    Optional<Categoria> findByNomeIgnoreCase(String nome);
}
