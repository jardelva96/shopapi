import axios from 'axios';

/*
 * ╔══════════════════════════════════════════════════════════════════╗
 * ║  produtoApi.js  -  Módulo centralizado das chamadas à API        ║
 * ║                                                                  ║
 * ║  Por que centralizar?                                            ║
 * ║    1. Um único lugar para configurar baseURL, headers, timeouts  ║
 * ║    2. Mais fácil de TESTAR (mock dos métodos)                    ║
 * ║    3. Quando a URL mudar (deploy), você troca em UM lugar só     ║
 * ╚══════════════════════════════════════════════════════════════════╝
 */

// Usa a variável de ambiente VITE_API_URL ou cai no localhost
const API_BASE =
  import.meta.env.VITE_API_URL || 'http://localhost:8080/api';

const api = axios.create({
  baseURL: API_BASE,
  headers: { 'Content-Type': 'application/json' },
  timeout: 10_000,
});

/**
 * Funções de alto nível para o catálogo de produtos.
 *
 * Todas retornam Promises (graças ao axios) — use com
 * async/await ou .then() no componente.
 */
export const produtoApi = {
  /** GET /api/produtos */
  listar: () => api.get('/produtos'),

  /** GET /api/produtos/{id} */
  buscarPorId: (id) => api.get(`/produtos/${id}`),

  /** GET /api/produtos/busca?nome=xxx */
  buscarPorNome: (nome) => api.get('/produtos/busca', { params: { nome } }),

  /** POST /api/produtos */
  criar: (dados) => api.post('/produtos', dados),

  /** PUT /api/produtos/{id} */
  atualizar: (id, dados) => api.put(`/produtos/${id}`, dados),

  /** DELETE /api/produtos/{id} */
  deletar: (id) => api.delete(`/produtos/${id}`),
};

/**
 * Categorias — mesmo padrão dos produtos.
 */
export const categoriaApi = {
  listar: () => api.get('/categorias'),
  buscarPorId: (id) => api.get(`/categorias/${id}`),
  criar: (dados) => api.post('/categorias', dados),
  atualizar: (id, dados) => api.put(`/categorias/${id}`, dados),
  deletar: (id) => api.delete(`/categorias/${id}`),
};
