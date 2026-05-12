package com.jardelvieira.shopapi.service;

import com.jardelvieira.shopapi.dto.CategoriaDTO;
import com.jardelvieira.shopapi.exception.RecursoNaoEncontradoException;
import com.jardelvieira.shopapi.exception.RegraDeNegocioException;
import com.jardelvieira.shopapi.model.Categoria;
import com.jardelvieira.shopapi.repository.CategoriaRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

/**
 * ╔══════════════════════════════════════════════════════════════════╗
 * ║  CategoriaService — REGRAS DE NEGÓCIO de Categoria               ║
 * ║                                                                  ║
 * ║  Responsabilidades da camada Service:                            ║
 * ║   1. Aplicar validações de negócio (não as de formato)           ║
 * ║   2. Orquestrar chamadas aos Repositories                        ║
 * ║   3. Lançar exceções de domínio quando algo der errado           ║
 * ║                                                                  ║
 * ║  @Service — marca para o Spring criar e gerenciar este bean      ║
 * ║  @RequiredArgsConstructor — Lombok gera o construtor com         ║
 * ║      todos os campos "final" → injeção via construtor            ║
 * ║      (forma RECOMENDADA, melhor que @Autowired no campo).        ║
 * ╚══════════════════════════════════════════════════════════════════╝
 */
@Service
@RequiredArgsConstructor
public class CategoriaService {

    private final CategoriaRepository categoriaRepository;

    /** Lista todas as categorias ativas. */
    public List<Categoria> listarAtivas() {
        return categoriaRepository.findByAtivoTrue();
    }

    /** Busca pelo ID — lança 404 se não existir. */
    public Categoria buscarPorId(Long id) {
        return categoriaRepository.findById(id)
                .orElseThrow(() -> new RecursoNaoEncontradoException(
                        "Categoria não encontrada: " + id));
    }

    /** Cria uma nova categoria. Falha se já existir uma com o mesmo nome. */
    public Categoria criar(CategoriaDTO dto) {
        categoriaRepository.findByNomeIgnoreCase(dto.getNome())
                .ifPresent(c -> {
                    throw new RegraDeNegocioException(
                            "Já existe uma categoria com o nome: " + dto.getNome());
                });

        Categoria categoria = new Categoria();
        categoria.setNome(dto.getNome());
        categoria.setDescricao(dto.getDescricao());
        return categoriaRepository.save(categoria);
    }

    /** Atualiza os campos editáveis da categoria. */
    public Categoria atualizar(Long id, CategoriaDTO dto) {
        Categoria categoria = buscarPorId(id);
        categoria.setNome(dto.getNome());
        categoria.setDescricao(dto.getDescricao());
        return categoriaRepository.save(categoria);
    }

    /**
     * Soft delete — marca a categoria como inativa.
     * Não removemos fisicamente para preservar histórico
     * (produtos antigos podem continuar apontando para ela).
     */
    public void deletar(Long id) {
        Categoria categoria = buscarPorId(id);
        categoria.setAtivo(false);
        categoriaRepository.save(categoria);
    }
}
