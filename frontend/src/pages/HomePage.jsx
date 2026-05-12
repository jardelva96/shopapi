import { useEffect, useState } from 'react';
import { produtoApi } from '../api/produtoApi.js';
import { ProdutoCard } from '../components/ProdutoCard.jsx';
import { BarraBusca } from '../components/BarraBusca.jsx';

/**
 * HomePage — página inicial do ShopAPI.
 *
 * Responsabilidades:
 *  1. Carregar a lista de produtos do backend ao montar
 *  2. Permitir busca por nome
 *  3. Exibir loading e mensagens de erro
 *
 * Hooks usados:
 *  - useState: guarda lista de produtos, loading, erro, etc.
 *  - useEffect: executa a chamada à API quando o componente monta
 */
export function HomePage() {
  const [produtos, setProdutos] = useState([]);
  const [carregando, setCarregando] = useState(true);
  const [erro, setErro] = useState(null);

  /**
   * Função reutilizável que busca da API e atualiza o estado.
   * Recebe um termo opcional para filtrar por nome.
   */
  const carregar = async (termo = '') => {
    setCarregando(true);
    setErro(null);
    try {
      const resp = termo
        ? await produtoApi.buscarPorNome(termo)
        : await produtoApi.listar();
      setProdutos(resp.data);
    } catch (e) {
      console.error(e);
      setErro(
        'Não foi possível carregar os produtos. ' +
        'Verifique se o backend está rodando na porta 8080.'
      );
    } finally {
      setCarregando(false);
    }
  };

  /* useEffect com [] = roda apenas uma vez, ao montar a página */
  useEffect(() => { carregar(); }, []);

  return (
    <div
      style={{
        padding: '24px',
        maxWidth: 1200,
        margin: '0 auto',
        fontFamily: 'system-ui, sans-serif',
      }}
    >
      {/* Cabeçalho */}
      <header style={{ marginBottom: 24 }}>
        <h1 style={{ color: '#0F2D4A', margin: 0 }}>🛒 ShopAPI</h1>
        <p style={{ color: '#555', marginTop: 4 }}>
          Catálogo de produtos — projeto didático do livro
          <em> "Java com Spring Boot — Do Zero ao Deploy"</em>
        </p>
      </header>

      {/* Busca */}
      <BarraBusca onBuscar={carregar} />

      {/* Estados visuais */}
      {carregando && <p>Carregando produtos…</p>}
      {erro && (
        <div
          style={{
            background: '#FFEBEE',
            border: '1px solid #ef9a9a',
            color: '#B71C1C',
            padding: 12,
            borderRadius: 6,
            marginBottom: 16,
          }}
        >
          {erro}
        </div>
      )}

      {!carregando && !erro && produtos.length === 0 && (
        <p style={{ color: '#666' }}>Nenhum produto encontrado.</p>
      )}

      {/* Grid de cards */}
      <div
        style={{
          display: 'grid',
          gridTemplateColumns: 'repeat(auto-fill, minmax(260px, 1fr))',
          gap: 16,
        }}
      >
        {produtos.map((produto) => (
          <ProdutoCard
            key={produto.id}
            produto={produto}
            onAdicionar={(p) => alert(`Adicionado: ${p.nome}`)}
          />
        ))}
      </div>

      <footer
        style={{
          marginTop: 40,
          color: '#888',
          textAlign: 'center',
          fontSize: 13,
        }}
      >
        © {new Date().getFullYear()} Jardel Vieira Alves — Material didático
      </footer>
    </div>
  );
}
