# 🛣 Roadmap do ShopAPI

Este projeto cobre o **Volume 1** do livro. Os volumes seguintes
adicionam funcionalidades em ordem crescente de complexidade.

---

## ✅ Volume 1 — IMPLEMENTADO (este repositório)

> _Do Zero ao Deploy — Fundamentos_

- [x] Cap. 1 — Visão geral e arquitetura
- [x] Cap. 2 — Ambiente Java 21 + Maven + PostgreSQL
- [x] Cap. 3 — Fundamentos: classes, Lombok, interfaces
- [x] Cap. 4 — API REST completa de Produtos (CRUD)
- [x] Cap. 5 — PostgreSQL + JPA + Flyway + relacionamentos
- [x] Cap. 6 — Frontend React + Vite + Axios
- [x] Cap. 7 — Estrutura de repositório GitHub profissional

**Bônus já entregues** (extraídos dos capítulos futuros):
- [x] Tratamento global de erros (Cap. 10)
- [x] Testes unitários com JUnit + Mockito (Cap. 11)
- [x] Swagger / OpenAPI (Cap. 15)

---

## 🚧 Volume 2 — Segurança e Domínio Completo

> _Branch sugerida: `vol2-auth-pedidos`_

- [ ] Cap. 8 — Spring Security + JWT
  - Entidade `Usuario` implementando `UserDetails`
  - `JwtAuthFilter`, `JwtService`
  - Endpoints `/api/auth/register` e `/api/auth/login`
  - Roles `USER` e `ADMIN` com `@PreAuthorize`
- [ ] Cap. 9 — Módulo de Pedidos
  - Entidades `Pedido`, `ItemPedido`, `StatusPedido`
  - Fluxo de status: `AGUARDANDO → PAGO → EM_SEPARACAO → ENVIADO → ENTREGUE`
  - Decremento atômico de estoque via `@Transactional`
- [ ] Cap. 10 — `@ControllerAdvice` refinado com exceções específicas
- [ ] Cap. 11 — Testes de integração com `@SpringBootTest` + H2

---

## 🚧 Volume 3 — Recursos Avançados

> _Branch sugerida: `vol3-uploads-cache-realtime`_

- [ ] Cap. 12 — Deploy no Railway (backend) + Vercel (frontend)
- [ ] Cap. 13 — Upload de imagens com `MultipartFile`
- [ ] Cap. 14 — Carrinho de compras (Context API no React)
- [ ] Cap. 15 — Swagger UI com autenticação JWT integrada
- [ ] Cap. 16 — Cache com Redis (`@Cacheable`, `@CacheEvict`)
- [ ] Cap. 17 — WebSocket / STOMP para notificações em tempo real
- [ ] Cap. 18 — Spring Boot Actuator + Prometheus + Grafana

---

## 🚧 Volume 4 — Final

> _Branch sugerida: `vol4-paginacao-buscas`_

- [ ] Cap. 19 — Paginação com `Pageable` e ordenação
- [ ] Cap. 20 — Busca avançada com `JpaSpecificationExecutor`
- [ ] CI/CD: GitHub Actions executando `mvn test` em cada PR
- [ ] Multi-stage `Dockerfile` para imagem leve em produção
- [ ] Monitoramento de logs (ELK stack ou Loki+Grafana)

---

## 📌 Convenção de branches

| Branch                | Conteúdo                                |
|-----------------------|-----------------------------------------|
| `main`                | Volume 1 estável                        |
| `vol2-auth-pedidos`   | trabalho do Volume 2                    |
| `vol3-uploads-cache-realtime` | trabalho do Volume 3            |
| `vol4-paginacao-buscas`       | trabalho do Volume 4 e CI/CD    |
| `feat/<feature>`      | feature isolada (ex.: `feat/upload-imagens`) |

> Cada PR deve referenciar o capítulo do livro que está implementando.
