# ShopAPI — Frontend (React + Vite)

Frontend do projeto **ShopAPI**, baseado no livro
*"Java com Spring Boot — Do Zero ao Deploy"* (Cap. 6).

![React](https://img.shields.io/badge/React-18-61dafb)
![Vite](https://img.shields.io/badge/Vite-5-646cff)
![Axios](https://img.shields.io/badge/Axios-1.x-5A29E4)

---

## 📑 Pré-requisitos

- **Node.js 18+** (recomendado 20) — <https://nodejs.org>
- O **backend Spring Boot** rodando em `http://localhost:8080`

---

## 🚀 Como rodar

```bash
cd frontend

# 1. Instalar dependências
npm install

# 2. Configurar a URL da API (opcional)
cp .env.example .env.local

# 3. Iniciar o servidor de desenvolvimento
npm run dev
```

Abra <http://localhost:5173> no navegador. O Vite faz **hot reload**:
qualquer alteração nos arquivos é refletida automaticamente.

---

## 📂 Estrutura

```
frontend/
├── index.html                  ← HTML base (Vite injeta o JS aqui)
├── package.json                ← dependências e scripts
├── vite.config.js              ← config do Vite (porta, proxy)
├── .env.example                ← variáveis de ambiente exemplo
└── src/
    ├── main.jsx                ← bootstrap do React
    ├── App.jsx                 ← componente raiz
    ├── api/
    │   └── produtoApi.js       ← chamadas Axios centralizadas
    ├── components/
    │   ├── ProdutoCard.jsx     ← card visual de produto
    │   └── BarraBusca.jsx      ← input de busca controlado
    └── pages/
        └── HomePage.jsx        ← página inicial (lista de produtos)
```

---

## 🌐 Variáveis de ambiente

| Variável      | Padrão                          | Descrição                          |
|---------------|----------------------------------|------------------------------------|
| `VITE_API_URL`| `http://localhost:8080/api`     | URL base da API Spring             |

> Variáveis devem começar com `VITE_` para o Vite expô-las ao código.
> Acesse via `import.meta.env.VITE_API_URL`.

---

## 🛠 Scripts disponíveis

```bash
npm run dev      # servidor de desenvolvimento (porta 5173)
npm run build    # gera bundle de produção em dist/
npm run preview  # serve a build localmente para teste
```

---

## 🎓 Onde cada conceito do livro está

| Conceito                                      | Arquivo                                                |
|-----------------------------------------------|--------------------------------------------------------|
| Cap. 6.2 — Axios e chamada à API              | [`src/api/produtoApi.js`](src/api/produtoApi.js)       |
| Cap. 6.3 — useState / useEffect               | [`src/pages/HomePage.jsx`](src/pages/HomePage.jsx)     |
| Cap. 6.3 — Componente visual de produto       | [`src/components/ProdutoCard.jsx`](src/components/ProdutoCard.jsx) |
| Tratamento de loading e erro                  | [`src/pages/HomePage.jsx`](src/pages/HomePage.jsx)     |
| Componente controlado (form)                  | [`src/components/BarraBusca.jsx`](src/components/BarraBusca.jsx) |

---

## ⚠️ Problemas comuns

**"Network Error / CORS"**
→ Garanta que o backend esteja rodando na porta 8080.
A configuração de CORS já está em [`backend/src/main/java/.../config/CorsConfig.java`](../backend/src/main/java/com/jardelvieira/shopapi/config/CorsConfig.java).

**"Tela em branco"**
→ Abra o DevTools (F12) → aba Console e veja a mensagem de erro.
Geralmente é a API offline ou variável de ambiente errada.
