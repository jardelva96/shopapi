# 🏗 Arquitetura do ShopAPI

Documento de referência sobre as decisões arquiteturais do projeto.

---

## Visão geral

ShopAPI segue a arquitetura clássica de aplicações web modernas:
**frontend desacoplado** + **API REST stateless** + **banco relacional**.

```
┌────────────────┐       HTTPS/JSON      ┌────────────────┐    JDBC/SQL     ┌────────────────┐
│   FRONTEND     │ ────────────────────▶ │    BACKEND     │ ──────────────▶ │   POSTGRESQL   │
│ React 18 + Vite│                       │ Spring Boot 3  │                 │       16       │
│   :5173        │ ◀──────────────────── │  Java 21 + JPA │ ◀────────────── │     :5432      │
└────────────────┘     CORS habilitado   └────────────────┘                 └────────────────┘
```

### Por que essa arquitetura?

| Aspecto                | Benefício                                                       |
|------------------------|-----------------------------------------------------------------|
| Frontend separado      | Pode-se trocar React por Vue/Angular sem mexer no backend       |
| API stateless          | Escala horizontal trivial — qualquer instância atende qualquer cliente |
| Banco relacional       | ACID, integridade referencial, ferramental maduro               |
| PostgreSQL específico  | Open-source, sólido em produção, ótimo para tipos avançados     |

---

## Camadas internas do backend

```
HTTP Request
    │
    ▼
┌────────────────────┐
│   Controller       │  → recebe HTTP, valida @Valid, devolve ResponseEntity
│   (camada Web)     │
└────────────────────┘
    │
    ▼
┌────────────────────┐
│   Service          │  → REGRAS DE NEGÓCIO, orquestra Repositories
│   (camada Domínio) │
└────────────────────┘
    │
    ▼
┌────────────────────┐
│   Repository       │  → acesso ao banco via JPA/Hibernate
│   (camada Dados)   │
└────────────────────┘
    │
    ▼
┌────────────────────┐
│   PostgreSQL       │
└────────────────────┘
```

### Regras de ouro

1. **Controller** nunca acessa Repository diretamente.
2. **Service** nunca expõe entidades em respostas (use DTOs).
3. **Repository** nunca contém regra de negócio.
4. **Model (Entity)** só conhece JPA — não conhece HTTP.
5. **Exceções de domínio** são lançadas no Service e tratadas no `GlobalExceptionHandler`.

---

## Tecnologias e por quê

| Tecnologia       | Versão | Motivo                                                         |
|------------------|--------|----------------------------------------------------------------|
| Java             | 21 LTS | Versão long-term, com pattern matching, virtual threads e records |
| Spring Boot      | 3.3    | Padrão da indústria, autoconfiguração, ecossistema enorme      |
| Spring Data JPA  | 3.3    | Abstração de ORM — escreve menos SQL                           |
| Hibernate        | 6.x    | Implementação JPA padrão                                       |
| PostgreSQL       | 16     | Banco SQL mais querido em pesquisas recentes (Stack Overflow)  |
| Flyway           | 10     | Versionamento de schema reproduzível em qualquer ambiente      |
| Maven            | 3.9    | Build estável, padrão Java                                     |
| React            | 18     | Lib frontend mais popular, ótima documentação                  |
| Vite             | 5      | Build tool moderna, hot reload instantâneo                     |
| Axios            | 1.x    | Cliente HTTP simples para o React                              |

---

## Decisões importantes

### Soft delete em vez de DELETE físico

Quando o usuário "remove" um produto, marcamos `ativo = false`.
Razões:
- Preserva o histórico (pedidos antigos continuam referenciando o produto)
- Permite "desfazer" um erro de remoção
- Cumpre exigências de auditoria em sistemas reais

### `BigDecimal` para preços

Nunca use `double` / `float` para dinheiro. São tipos binários e
sofrem erros de arredondamento (`0.1 + 0.2 != 0.3`).

`BigDecimal` é decimal puro — é o padrão em sistemas financeiros.

### DTO em vez de expor a entidade

O DTO (`ProdutoDTO`) é o "contrato" entre a API e o cliente.
A entidade (`Produto`) é o "espelho da tabela".

Separar os dois:
- Esconde campos internos (audit, FKs internas)
- Permite validar com `@NotBlank`, `@Min` etc. só na entrada
- Evita que mudar a tabela quebre os clientes da API

### `FetchType.LAZY` por padrão

Quando uma entidade tem outra associada (`@ManyToOne`), o Hibernate
carrega LAZY (só quando o campo é acessado).

Evita o famoso **N+1 problem** e queries gigantes desnecessárias.

### Migrations Flyway em vez de `ddl-auto=update`

Em desenvolvimento, é tentador usar `ddl-auto=update` (Hibernate
gera ALTER TABLE automaticamente). Em produção, isso é **perigoso**.

Com Flyway:
- Cada mudança de schema vira um arquivo `.sql` versionado
- O time todo executa as mesmas migrations, na mesma ordem
- O histórico do schema é versionado junto com o código no Git

---

## Onde estender no futuro

| Necessidade                | Cap. do livro | Tecnologia sugerida              |
|----------------------------|---------------|----------------------------------|
| Autenticação                | Vol. 2 / Cap. 8 | Spring Security + JWT          |
| Pedidos e carrinho          | Vol. 2 / Cap. 9 | @Transactional + States         |
| Upload de imagens           | Vol. 3 / Cap. 13 | MultipartFile / S3              |
| Cache em alta carga         | Vol. 3 / Cap. 16 | Redis + Spring Cache            |
| Notificações tempo real     | Vol. 3 / Cap. 17 | WebSocket / STOMP               |
| Observabilidade             | Vol. 3 / Cap. 18 | Actuator + Prometheus + Grafana |
| Listas grandes              | Vol. 4 / Cap. 19 | `Pageable` (já suportado)       |
| Filtros dinâmicos           | Vol. 4 / Cap. 20 | JPA Specification               |
| Deploy                      | Vol. 4 / Cap. 12 | Railway (backend) + Vercel (front) |
