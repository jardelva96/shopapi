# 🛒 ShopAPI — E-commerce com Spring Boot e React

> Projeto didático que acompanha o livro
> **"Java com Spring Boot — Do Zero ao Deploy"** (Volume 1)
> de **Jardel Vieira Alves**.
>
> Aqui você encontra o código-fonte completo, organizado, comentado
> linha a linha e pronto para ser explorado por estudantes que querem
> aprender Java moderno com Spring Boot construindo um projeto real.

![Java](https://img.shields.io/badge/Java-21-blue)
![Spring Boot](https://img.shields.io/badge/Spring_Boot-3.3-6DB33F)
![PostgreSQL](https://img.shields.io/badge/PostgreSQL-16-336791)
![React](https://img.shields.io/badge/React-18-61dafb)
![Vite](https://img.shields.io/badge/Vite-5-646cff)
![License](https://img.shields.io/badge/license-MIT-green)

---

## 📚 O que é o ShopAPI?

Uma API REST de **e-commerce** com frontend em React. Permite:

- ✅ CRUD completo de **Produtos** (Cap. 4)
- ✅ Organização de produtos por **Categorias** (Cap. 5.3)
- ✅ Banco de dados **PostgreSQL** com migrations Flyway (Cap. 5)
- ✅ Frontend **React 18 + Vite** consumindo a API (Cap. 6)
- ✅ Documentação **Swagger** interativa (Cap. 15 bônus)
- ✅ **Tratamento global de erros** padronizado (Cap. 10 bônus)
- ✅ **Testes** unitários com JUnit 5 + Mockito (Cap. 11 bônus)

---

## 🏗 Arquitetura

```
┌──────────────────────┐       ┌──────────────────────┐       ┌──────────────────────┐
│       Frontend       │ HTTP  │        Backend       │ JDBC  │     PostgreSQL       │
│  React 18 + Vite     │──────▶│   Spring Boot 3.3    │──────▶│      16 + Flyway     │
│  Axios + useEffect   │       │   Java 21 + Maven    │       │   tabelas: produtos, │
│       :5173          │◀──────│        :8080         │◀──────│        categorias    │
└──────────────────────┘       └──────────────────────┘       └──────────────────────┘
```

Dentro do backend, **arquitetura em 3 camadas**:

```
Controller (HTTP) ──▶ Service (Negócio) ──▶ Repository (Banco)
```

📐 Documentação detalhada da arquitetura: [`docs/ARCHITECTURE.md`](docs/ARCHITECTURE.md)

---

## 🚀 Quickstart (5 minutos)

### Pré-requisitos

| Ferramenta  | Versão        |
|-------------|---------------|
| Java JDK    | **21 LTS**    |
| Maven       | 3.9+          |
| Node.js     | 18+ (20 ideal)|
| PostgreSQL  | 16+           |

### 1️⃣ Crie o banco

```bash
psql -U postgres -c "CREATE DATABASE shopapi;"
```

> Ou use o atalho com Docker:
> ```bash
> docker run -d --name shopapi-postgres -p 5432:5432 \
>   -e POSTGRES_PASSWORD=postgres123 -e POSTGRES_DB=shopapi postgres:16
> ```

### 2️⃣ Suba o backend

```bash
cd backend
mvn spring-boot:run
```

API em <http://localhost:8080> · Swagger em <http://localhost:8080/swagger-ui.html>

### 3️⃣ Suba o frontend

```bash
cd frontend
npm install
npm run dev
```

App em <http://localhost:5173>

---

## 📂 Estrutura do repositório

```
shopapi/
├── backend/                ← Spring Boot 3.3 (Java 21)
│   ├── pom.xml
│   ├── src/main/java/...   ← Controller / Service / Repository / Model / DTO
│   ├── src/main/resources/ ← application.properties + migrations Flyway
│   ├── src/test/java/...   ← testes JUnit + Mockito
│   └── README.md           ← documentação do backend
│
├── frontend/               ← React 18 + Vite
│   ├── package.json
│   ├── src/api/            ← chamadas Axios à API
│   ├── src/components/     ← componentes visuais (Card, BarraBusca)
│   ├── src/pages/          ← páginas da aplicação
│   └── README.md           ← documentação do frontend
│
├── docs/
│   ├── ARCHITECTURE.md     ← visão arquitetural detalhada
│   └── ROADMAP.md          ← o que vem nos Vol. 2, 3 e 4
│
├── .gitignore
├── .editorconfig
├── LICENSE
└── README.md               ← este arquivo
```

---

## 🌐 Endpoints da API

### Produtos

| Método | URL                              | Descrição                  |
|--------|----------------------------------|----------------------------|
| GET    | `/api/produtos`                  | Lista produtos ativos      |
| GET    | `/api/produtos/{id}`             | Busca por ID               |
| GET    | `/api/produtos/busca?nome=xxx`   | Busca por nome (parcial)   |
| POST   | `/api/produtos`                  | Cria produto               |
| PUT    | `/api/produtos/{id}`             | Atualiza produto           |
| DELETE | `/api/produtos/{id}`             | Soft delete                |

### Categorias

| Método | URL                       | Descrição                |
|--------|---------------------------|--------------------------|
| GET    | `/api/categorias`         | Lista categorias ativas  |
| GET    | `/api/categorias/{id}`    | Busca por ID             |
| POST   | `/api/categorias`         | Cria categoria           |
| PUT    | `/api/categorias/{id}`    | Atualiza                 |
| DELETE | `/api/categorias/{id}`    | Soft delete              |

📋 Documentação completa e interativa: <http://localhost:8080/swagger-ui.html>

---

## 🎓 Conteúdo do livro mapeado para o código

| Capítulo                                | Onde está                                           |
|-----------------------------------------|-----------------------------------------------------|
| 1 — Visão geral do projeto              | [`docs/ARCHITECTURE.md`](docs/ARCHITECTURE.md)      |
| 2 — Spring Initializr + estrutura       | [`backend/pom.xml`](backend/pom.xml) e árvore       |
| 3 — Fundamentos Java + Lombok           | [`backend/src/main/java/.../model/`](backend/src/main/java/com/jardelvieira/shopapi/model) |
| 4 — API REST de Produtos                | [`backend/src/main/java/.../controller/`](backend/src/main/java/com/jardelvieira/shopapi/controller) |
| 5 — PostgreSQL + JPA + Flyway           | [`backend/src/main/resources/db/migration/`](backend/src/main/resources/db/migration) |
| 6 — React + Axios + componentes         | [`frontend/src/`](frontend/src)                     |
| 7 — Publicação no GitHub                | este arquivo + `.gitignore`                         |
| 10 (bônus) — Tratamento de erros        | [`backend/src/main/java/.../exception/`](backend/src/main/java/com/jardelvieira/shopapi/exception) |
| 11 (bônus) — Testes                     | [`backend/src/test/java/...`](backend/src/test/java) |
| 15 (bônus) — Swagger                    | [`backend/src/main/java/.../config/SwaggerConfig.java`](backend/src/main/java/com/jardelvieira/shopapi/config/SwaggerConfig.java) |

---

## 🛣️ Roadmap

Veja [`docs/ROADMAP.md`](docs/ROADMAP.md) para o conteúdo dos próximos volumes:

- **Vol. 2** — JWT, autenticação, usuários, pedidos
- **Vol. 3** — Upload de imagens, Redis cache, WebSocket
- **Vol. 4** — Paginação, busca avançada, deploy em Railway/Vercel

---

## 🤝 Para estudantes e professores

Este projeto foi feito como **material didático**. Você pode:

- 📖 Usar para estudar Java moderno com Spring Boot 3
- 🎓 Adotar como base em cursos / aulas / oficinas (peça apenas a referência ao autor)
- 🛠 Estender com suas próprias funcionalidades (forks são bem-vindos)
- 🐛 Abrir Issues / Pull Requests com sugestões e correções

Cada arquivo `.java`, `.sql`, `.jsx` tem **comentários explicando o porquê** das decisões — não apenas o que o código faz.

---

## 📜 Licença

Este projeto é distribuído sob a licença **MIT** — veja [`LICENSE`](LICENSE).
O conteúdo do livro é de propriedade do autor; este código pode ser
usado livremente para fins educacionais e comerciais.

---

## 👤 Autor

**Jardel Vieira Alves**
📧 jardelmgdata@gmail.com
🐙 GitHub: [github.com/jardel-alves](https://github.com/jardel-alves)
