-- =====================================================================
--  V2__create_table_produtos.sql
--
--  Cria a tabela "produtos" e a relaciona com "categorias" via FK.
--  Inclui:
--    - constraints de check (preço > 0, estoque >= 0)
--    - índices para acelerar buscas frequentes
--    - seed inicial com produtos de demonstração
-- =====================================================================

CREATE TABLE produtos (
    id              BIGSERIAL PRIMARY KEY,
    nome            VARCHAR(200) NOT NULL,
    descricao       TEXT,
    preco           NUMERIC(10, 2) NOT NULL CHECK (preco > 0),
    estoque         INTEGER NOT NULL DEFAULT 0 CHECK (estoque >= 0),
    ativo           BOOLEAN NOT NULL DEFAULT TRUE,
    imagem_url      VARCHAR(500),
    categoria_id    BIGINT REFERENCES categorias(id),
    criado_em       TIMESTAMP NOT NULL DEFAULT NOW(),
    atualizado_em   TIMESTAMP
);

-- Índices: aceleram filtros frequentes em listagens
CREATE INDEX idx_produtos_ativo     ON produtos(ativo);
CREATE INDEX idx_produtos_categoria ON produtos(categoria_id);
CREATE INDEX idx_produtos_nome      ON produtos(nome);

-- Seed: alguns produtos de exemplo para testar a API logo de cara
INSERT INTO produtos (nome, descricao, preco, estoque, categoria_id) VALUES
    ('Notebook Gamer Pro', 'Processador i9, 32GB RAM, RTX 4070, SSD 1TB', 8999.99, 15, 1),
    ('Mouse Gamer RGB',    'Mouse com sensor óptico de alta precisão',     189.90, 50, 1),
    ('Teclado Mecânico',   'Teclado mecânico com switches Cherry MX Blue', 549.00, 30, 1),
    ('Camiseta Básica',    'Camiseta 100% algodão, várias cores',          59.90, 200, 2),
    ('Sofá 3 Lugares',     'Sofá retrátil e reclinável, tecido suede',   2499.00, 8, 3),
    ('Livro Java Spring',  'Guia prático de Spring Boot 3 e Java 21',      89.90, 100, 4),
    ('Tênis de Corrida',   'Tênis com amortecimento e respirabilidade',    349.90, 40, 5);
