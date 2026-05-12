package com.jardelvieira.shopapi.controller;

import com.jardelvieira.shopapi.dto.CategoriaDTO;
import com.jardelvieira.shopapi.model.Categoria;
import com.jardelvieira.shopapi.service.CategoriaService;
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
 * Endpoints REST de Categorias.
 *
 * Mantém a mesma estrutura do ProdutoController:
 *  Controller → Service → Repository → Banco
 */
@RestController
@RequestMapping("/api/categorias")
@RequiredArgsConstructor
@CrossOrigin(origins = "http://localhost:5173")
@Tag(name = "Categorias", description = "Gerenciamento de categorias de produtos")
public class CategoriaController {

    private final CategoriaService categoriaService;

    @GetMapping
    @Operation(summary = "Listar categorias ativas")
    public ResponseEntity<List<Categoria>> listar() {
        return ResponseEntity.ok(categoriaService.listarAtivas());
    }

    @GetMapping("/{id}")
    @Operation(summary = "Buscar categoria por ID")
    public ResponseEntity<Categoria> buscar(@PathVariable Long id) {
        return ResponseEntity.ok(categoriaService.buscarPorId(id));
    }

    @PostMapping
    @Operation(summary = "Criar categoria")
    public ResponseEntity<Categoria> criar(@Valid @RequestBody CategoriaDTO dto) {
        Categoria criada = categoriaService.criar(dto);
        return ResponseEntity
                .created(URI.create("/api/categorias/" + criada.getId()))
                .body(criada);
    }

    @PutMapping("/{id}")
    @Operation(summary = "Atualizar categoria")
    public ResponseEntity<Categoria> atualizar(
            @PathVariable Long id,
            @Valid @RequestBody CategoriaDTO dto) {
        return ResponseEntity.ok(categoriaService.atualizar(id, dto));
    }

    @DeleteMapping("/{id}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    @Operation(summary = "Remover categoria (soft delete)")
    public void deletar(@PathVariable Long id) {
        categoriaService.deletar(id);
    }
}
