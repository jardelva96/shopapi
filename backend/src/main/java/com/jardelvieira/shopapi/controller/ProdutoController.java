package com.jardelvieira.shopapi.controller;

import com.jardelvieira.shopapi.dto.ProdutoDTO;
import com.jardelvieira.shopapi.model.Produto;
import com.jardelvieira.shopapi.service.ProdutoService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.net.URI;
import java.util.List;

/**
 * ╔══════════════════════════════════════════════════════════════════╗
 * ║  ProdutoController — CAMADA HTTP de Produto                      ║
 * ║                                                                  ║
 * ║  Aqui exposemos os endpoints REST que o frontend (e qualquer     ║
 * ║  outro cliente) vai chamar.                                      ║
 * ║                                                                  ║
 * ║  Mapeamento dos endpoints (livro, Cap. 4.1):                     ║
 * ║   GET    /api/produtos        → listar                           ║
 * ║   GET    /api/produtos/{id}   → buscar por id                    ║
 * ║   GET    /api/produtos/busca  → filtrar por nome (?nome=...)     ║
 * ║   POST   /api/produtos        → criar                            ║
 * ║   PUT    /api/produtos/{id}   → atualizar                        ║
 * ║   DELETE /api/produtos/{id}   → soft-delete                      ║
 * ║                                                                  ║
 * ║  Anotações importantes:                                          ║
 * ║   @RestController     → marca como controller REST (retorna JSON)║
 * ║   @RequestMapping     → caminho base de todos os endpoints       ║
 * ║   @CrossOrigin        → permite o React (porta 5173) chamar      ║
 * ║   @Valid              → dispara a validação do DTO recebido      ║
 * ╚══════════════════════════════════════════════════════════════════╝
 */
@RestController
@RequestMapping("/api/produtos")
@RequiredArgsConstructor
@CrossOrigin(origins = "http://localhost:5173")
@Tag(name = "Produtos", description = "Gerenciamento do catálogo de produtos")
public class ProdutoController {

    private final ProdutoService produtoService;

    /** GET /api/produtos — lista todos os produtos ativos. */
    @GetMapping
    @Operation(summary = "Listar produtos", description = "Retorna todos os produtos ativos")
    public ResponseEntity<List<Produto>> listar() {
        return ResponseEntity.ok(produtoService.listarAtivos());
    }

    /** GET /api/produtos/{id} — busca por ID. */
    @GetMapping("/{id}")
    @Operation(summary = "Buscar produto", description = "Retorna o produto pelo ID")
    public ResponseEntity<Produto> buscar(@PathVariable Long id) {
        return ResponseEntity.ok(produtoService.buscarPorId(id));
    }

    /** GET /api/produtos/busca?nome=xxx — busca por termo no nome. */
    @GetMapping("/busca")
    @Operation(summary = "Buscar por nome")
    public ResponseEntity<List<Produto>> buscarPorNome(@RequestParam String nome) {
        return ResponseEntity.ok(produtoService.buscarPorNome(nome));
    }

    /**
     * POST /api/produtos — cria novo produto.
     *
     * @Valid → dispara a validação dos campos do DTO ANTES de o método
     *          executar. Se algum campo estiver inválido, o
     *          GlobalExceptionHandler captura e responde HTTP 400.
     */
    @PostMapping
    @Operation(summary = "Criar produto")
    public ResponseEntity<Produto> criar(@Valid @RequestBody ProdutoDTO dto) {
        Produto criado = produtoService.criar(dto);
        // URI do novo recurso → cabeçalho "Location"
        URI location = URI.create("/api/produtos/" + criado.getId());
        return ResponseEntity.created(location).body(criado);
    }

    /** PUT /api/produtos/{id} — atualiza um produto existente. */
    @PutMapping("/{id}")
    @Operation(summary = "Atualizar produto")
    public ResponseEntity<Produto> atualizar(
            @PathVariable Long id,
            @Valid @RequestBody ProdutoDTO dto) {
        return ResponseEntity.ok(produtoService.atualizar(id, dto));
    }

    /** DELETE /api/produtos/{id} — soft delete (não remove fisicamente). */
    @DeleteMapping("/{id}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    @Operation(summary = "Remover produto (soft delete)")
    public void deletar(@PathVariable Long id) {
        produtoService.deletar(id);
    }
}
