package com.jardelvieira.shopapi.service;

import com.jardelvieira.shopapi.dto.ProdutoDTO;
import com.jardelvieira.shopapi.exception.RecursoNaoEncontradoException;
import com.jardelvieira.shopapi.model.Categoria;
import com.jardelvieira.shopapi.model.Produto;
import com.jardelvieira.shopapi.repository.CategoriaRepository;
import com.jardelvieira.shopapi.repository.ProdutoRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

/**
 * ╔══════════════════════════════════════════════════════════════════╗
 * ║  ProdutoService — REGRAS DE NEGÓCIO de Produto                   ║
 * ║                                                                  ║
 * ║  Esta classe contém as operações de alto nível do domínio        ║
 * ║  de Produtos: listar, criar, atualizar, soft-delete.             ║
 * ║                                                                  ║
 * ║  Ela NÃO conhece HTTP — o Controller é que se encarrega disso.   ║
 * ║  Ela NÃO conhece SQL — o Repository é que se encarrega disso.    ║
 * ║                                                                  ║
 * ║  Esse isolamento facilita TESTAR (basta mockar os Repositories). ║
 * ╚══════════════════════════════════════════════════════════════════╝
 */
@Service
@RequiredArgsConstructor
public class ProdutoService {

    private final ProdutoRepository produtoRepository;
    private final CategoriaRepository categoriaRepository;

    /** Lista produtos ativos (não-removidos). */
    public List<Produto> listarAtivos() {
        return produtoRepository.findByAtivoTrue();
    }

    /** Busca por ID — lança 404 se não existir. */
    public Produto buscarPorId(Long id) {
        return produtoRepository.findById(id)
                .orElseThrow(() -> new RecursoNaoEncontradoException(
                        "Produto não encontrado: " + id));
    }

    /** Busca por nome contendo o termo. */
    public List<Produto> buscarPorNome(String termo) {
        return produtoRepository.findByNomeContainingIgnoreCase(termo);
    }

    /** Cria um novo produto a partir do DTO recebido. */
    public Produto criar(ProdutoDTO dto) {
        Produto produto = new Produto();
        aplicarDados(produto, dto);
        return produtoRepository.save(produto);
    }

    /** Atualiza um produto existente. Lança 404 se o ID não existir. */
    public Produto atualizar(Long id, ProdutoDTO dto) {
        Produto produto = buscarPorId(id);
        aplicarDados(produto, dto);
        return produtoRepository.save(produto);
    }

    /**
     * Soft delete — não removemos fisicamente do banco.
     * Apenas marcamos ativo=false. Histórico preservado.
     */
    public void deletar(Long id) {
        Produto produto = buscarPorId(id);
        produto.setAtivo(false);
        produtoRepository.save(produto);
    }

    /**
     * Aplica os dados do DTO no produto, incluindo o vínculo
     * com a categoria (se categoriaId vier preenchido).
     *
     * Método privado: utilitário interno da classe.
     */
    private void aplicarDados(Produto produto, ProdutoDTO dto) {
        produto.setNome(dto.getNome());
        produto.setDescricao(dto.getDescricao());
        produto.setPreco(dto.getPreco());
        produto.setEstoque(dto.getEstoque());

        if (dto.getCategoriaId() != null) {
            Categoria categoria = categoriaRepository.findById(dto.getCategoriaId())
                    .orElseThrow(() -> new RecursoNaoEncontradoException(
                            "Categoria não encontrada: " + dto.getCategoriaId()));
            produto.setCategoria(categoria);
        } else {
            produto.setCategoria(null);
        }
    }
}
