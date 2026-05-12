package com.jardelvieira.shopapi.service;

import com.jardelvieira.shopapi.dto.ProdutoDTO;
import com.jardelvieira.shopapi.exception.RecursoNaoEncontradoException;
import com.jardelvieira.shopapi.model.Produto;
import com.jardelvieira.shopapi.repository.CategoriaRepository;
import com.jardelvieira.shopapi.repository.ProdutoRepository;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.math.BigDecimal;
import java.util.List;
import java.util.Optional;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.times;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;

/**
 * Testes unitários do ProdutoService.
 *
 * Estratégia: mockamos o Repository (Mockito) para não tocar o banco.
 * Isso é o cerne do "teste unitário" — isolar a classe testada
 * de suas dependências.
 */
@ExtendWith(MockitoExtension.class)
@DisplayName("Testes do ProdutoService")
class ProdutoServiceTest {

    @Mock
    private ProdutoRepository produtoRepository;

    @Mock
    private CategoriaRepository categoriaRepository;

    @InjectMocks
    private ProdutoService produtoService;

    private Produto produtoMock;

    @BeforeEach
    void setUp() {
        produtoMock = new Produto();
        produtoMock.setId(1L);
        produtoMock.setNome("Teclado Mecânico");
        produtoMock.setPreco(new BigDecimal("299.90"));
        produtoMock.setEstoque(50);
        produtoMock.setAtivo(true);
    }

    @Test
    @DisplayName("Deve listar apenas produtos ativos")
    void listarAtivos_deveRetornarSomenteProdutosAtivos() {
        when(produtoRepository.findByAtivoTrue())
                .thenReturn(List.of(produtoMock));

        List<Produto> resultado = produtoService.listarAtivos();

        assertThat(resultado).hasSize(1);
        assertThat(resultado.get(0).getNome()).isEqualTo("Teclado Mecânico");
        verify(produtoRepository, times(1)).findByAtivoTrue();
    }

    @Test
    @DisplayName("Deve lançar exceção ao buscar produto inexistente")
    void buscarPorId_deveLancarExcecaoSeNaoExistir() {
        when(produtoRepository.findById(99L))
                .thenReturn(Optional.empty());

        assertThatThrownBy(() -> produtoService.buscarPorId(99L))
                .isInstanceOf(RecursoNaoEncontradoException.class)
                .hasMessageContaining("99");
    }

    @Test
    @DisplayName("Deve criar produto corretamente")
    void criar_deveSalvarERetornarProduto() {
        ProdutoDTO dto = new ProdutoDTO();
        dto.setNome("Mouse Gamer");
        dto.setPreco(new BigDecimal("189.90"));
        dto.setEstoque(30);

        when(produtoRepository.save(any(Produto.class)))
                .thenReturn(produtoMock);

        Produto resultado = produtoService.criar(dto);

        assertThat(resultado).isNotNull();
        verify(produtoRepository, times(1)).save(any(Produto.class));
    }

    @Test
    @DisplayName("Soft delete: deve marcar ativo=false sem remover do banco")
    void deletar_deveMarcarComoInativo() {
        when(produtoRepository.findById(1L))
                .thenReturn(Optional.of(produtoMock));
        when(produtoRepository.save(any(Produto.class)))
                .thenReturn(produtoMock);

        produtoService.deletar(1L);

        assertThat(produtoMock.getAtivo()).isFalse();
        verify(produtoRepository, times(1)).save(produtoMock);
    }
}
