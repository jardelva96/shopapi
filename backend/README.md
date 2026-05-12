# ShopAPI — Backend (Spring Boot)

> Backend REST do projeto **ShopAPI**, baseado no livro
> *"Java com Spring Boot — Do Zero ao Deploy"* (Vol. 1) de **Jardel Vieira Alves**.

![Java](https://img.shields.io/badge/Java-21-blue)
![Spring Boot](https://img.shields.io/badge/Spring_Boot-3.3-green)
![PostgreSQL](https://img.shields.io/badge/PostgreSQL-16-blue)
![Flyway](https://img.shields.io/badge/Flyway-10-red)
![Maven](https://img.shields.io/badge/Maven-3.9-orange)

---

## 📑 Sumário

- [Arquitetura](#-arquitetura)
- [Pré-requisitos](#-pré-requisitos)
- [Como rodar](#-como-rodar)
- [Endpoints da API](#-endpoints-da-api)
- [Estrutura de pastas](#-estrutura-de-pastas)
- [Capítulos do livro implementados](#-capítulos-do-livro-implementados)
- [Comandos úteis](#-comandos-úteis)

---

## 🏗 Arquitetura

```
┌──────────────┐   HTTP/JSON   ┌──────────────┐   JPA/SQL   ┌──────────────┐
│  Frontend    │──────────────▶│   Backend    │────────────▶│  PostgreSQL  │
│  React 18    │               │ Spring Boot  │             │     16       │
│  porta 5173  │◀──────────────│  porta 8080  │◀────────────│  porta 5432  │
└──────────────┘               └──────────────┘             └──────────────┘
```

Arquitetura em **3 camadas** dentro do backend:

```
Controller (HTTP) ──▶ Service (Negócio) ──▶ Repository (Banco)
```

Cada camada conhece apenas a camada imediatamente abaixo —
isso facilita testes, manutenção e evolução do código.

---

## ✅ Pré-requisitos

| Ferramenta  | Versão        | Onde baixar                                |
|-------------|---------------|--------------------------------------------|
| Java JDK    | **21 LTS**    | <https://adoptium.net>                     |
| Maven       | 3.9+          | <https://maven.apache.org>                 |
| PostgreSQL  | 16+           | <https://www.postgresql.org/download/>     |
| (Opcional)  | Docker        | <https://docker.com>                       |

### Verifique a instalação:

```bash
java -version    # deve mostrar 21.x
mvn  -version    # 3.9+
psql --version   # 16+
```

---

## 🚀 Como rodar

### 1. Crie o banco no PostgreSQL

```bash
psql -U postgres
```
```sql
CREATE DATABASE shopapi;
\q
```

> 💡 Ajuste o usuário/senha em [`src/main/resources/application.properties`](src/main/resources/application.properties) se necessário.

### 2. Suba a aplicação

```bash
cd backend
mvn spring-boot:run
```

A API ficará disponível em:

- 🌐 **Base URL:** <http://localhost:8080/api>
- 📚 **Swagger UI:** <http://localhost:8080/swagger-ui.html>
- 📋 **OpenAPI JSON:** <http://localhost:8080/api-docs>

> Na primeira execução, o **Flyway** cria as tabelas automaticamente
> e popula com produtos/categorias de exemplo.

---

## 🌐 Endpoints da API

### Produtos

| Método | URL                              | Descrição                       | Body |
|--------|----------------------------------|---------------------------------|------|
| GET    | `/api/produtos`                  | Lista produtos ativos           | –    |
| GET    | `/api/produtos/{id}`             | Busca produto por ID            | –    |
| GET    | `/api/produtos/busca?nome=xxx`   | Busca por nome (parcial)        | –    |
| POST   | `/api/produtos`                  | Cria novo produto               | `ProdutoDTO` |
| PUT    | `/api/produtos/{id}`             | Atualiza produto existente      | `ProdutoDTO` |
| DELETE | `/api/produtos/{id}`             | Soft delete (marca inativo)     | –    |

### Categorias

| Método | URL                       | Descrição                  | Body |
|--------|---------------------------|----------------------------|------|
| GET    | `/api/categorias`         | Lista categorias ativas    | –    |
| GET    | `/api/categorias/{id}`    | Busca categoria por ID     | –    |
| POST   | `/api/categorias`         | Cria nova categoria        | `CategoriaDTO` |
| PUT    | `/api/categorias/{id}`    | Atualiza categoria         | `CategoriaDTO` |
| DELETE | `/api/categorias/{id}`    | Soft delete                | –    |

### Exemplo de chamadas (cURL):

```bash
# Listar produtos
curl http://localhost:8080/api/produtos

# Criar produto
curl -X POST http://localhost:8080/api/produtos \
  -H "Content-Type: application/json" \
  -d '{
    "nome": "Notebook Gamer",
    "descricao": "i9, 32GB, RTX 4070",
    "preco": 8999.99,
    "estoque": 10,
    "categoriaId": 1
  }'

# Atualizar
curl -X PUT http://localhost:8080/api/produtos/1 \
  -H "Content-Type: application/json" \
  -d '{ "nome": "Notebook Pro", "preco": 9499.99, "estoque": 5 }'

# Remover (soft delete)
curl -X DELETE http://localhost:8080/api/produtos/1
```

---

## 📂 Estrutura de pastas

```
backend/
├── pom.xml                                  ← dependências Maven
├── src/
│   ├── main/
│   │   ├── java/com/jardelvieira/shopapi/
│   │   │   ├── ShopApiApplication.java     ← @SpringBootApplication
│   │   │   ├── config/
│   │   │   │   ├── CorsConfig.java         ← libera o React (5173)
│   │   │   │   └── SwaggerConfig.java      ← /swagger-ui.html
│   │   │   ├── controller/
│   │   │   │   ├── ProdutoController.java  ← endpoints REST
│   │   │   │   └── CategoriaController.java
│   │   │   ├── service/
│   │   │   │   ├── ProdutoService.java     ← regras de negócio
│   │   │   │   └── CategoriaService.java
│   │   │   ├── repository/
│   │   │   │   ├── ProdutoRepository.java  ← JpaRepository
│   │   │   │   └── CategoriaRepository.java
│   │   │   ├── model/
│   │   │   │   ├── Produto.java            ← @Entity
│   │   │   │   └── Categoria.java
│   │   │   ├── dto/
│   │   │   │   ├── ProdutoDTO.java         ← validação @Valid
│   │   │   │   └── CategoriaDTO.java
│   │   │   └── exception/
│   │   │       ├── GlobalExceptionHandler.java
│   │   │       ├── RecursoNaoEncontradoException.java
│   │   │       ├── RegraDeNegocioException.java
│   │   │       └── ErroDTO.java
│   │   └── resources/
│   │       ├── application.properties      ← config principal
│   │       ├── application-prod.properties ← perfil produção
│   │       └── db/migration/
│   │           ├── V1__create_table_categorias.sql
│   │           └── V2__create_table_produtos.sql
│   └── test/
│       ├── java/.../ProdutoServiceTest.java
│       └── resources/application.properties (H2 in-memory)
└── README.md
```

---

## 📖 Capítulos do livro implementados

| Cap. | Tema                                     | Onde está no código                         |
|------|------------------------------------------|---------------------------------------------|
| 1    | Visão geral do projeto                   | [`docs/ARCHITECTURE.md`](../docs/ARCHITECTURE.md) |
| 2    | Estrutura Maven + Spring Initializr      | [`pom.xml`](pom.xml)                        |
| 3    | Modelo de domínio + Lombok               | [`model/Produto.java`](src/main/java/com/jardelvieira/shopapi/model/Produto.java) |
| 4    | API REST de Produtos (CRUD)              | [`controller/ProdutoController.java`](src/main/java/com/jardelvieira/shopapi/controller/ProdutoController.java) |
| 5    | PostgreSQL + JPA + Flyway                | [`resources/db/migration/`](src/main/resources/db/migration/) |
| 5.3  | Relacionamentos: Produto × Categoria     | [`model/Categoria.java`](src/main/java/com/jardelvieira/shopapi/model/Categoria.java) |
| 10   | Tratamento global de erros (bônus)       | [`exception/GlobalExceptionHandler.java`](src/main/java/com/jardelvieira/shopapi/exception/GlobalExceptionHandler.java) |
| 11   | Testes com JUnit + Mockito (bônus)       | [`test/.../ProdutoServiceTest.java`](src/test/java/com/jardelvieira/shopapi/service/ProdutoServiceTest.java) |
| 15   | Swagger / OpenAPI (bônus)                | [`config/SwaggerConfig.java`](src/main/java/com/jardelvieira/shopapi/config/SwaggerConfig.java) |

---

## 🛠 Comandos úteis

```bash
# Rodar a aplicação
mvn spring-boot:run

# Rodar os testes
mvn test

# Empacotar como JAR
mvn clean package

# Rodar o JAR gerado
java -jar target/shopapi-1.0.0.jar

# Forçar perfil de produção
java -jar target/shopapi-1.0.0.jar --spring.profiles.active=prod
```

---

## 🔮 Próximos volumes do livro

- **Vol. 2** — Autenticação JWT, módulo de Usuários e Pedidos
- **Vol. 3** — Upload de imagens, cache Redis, WebSocket, Actuator
- **Vol. 4** — Paginação, busca avançada, deploy em Railway / Vercel

> Cada volume tem sua própria branch neste repositório, permitindo
> acompanhar a evolução do projeto passo a passo.
