-- =====================================================================
--  V1__create_table_categorias.sql
--
--  Primeira migration do Flyway. Cria a tabela "categorias"
--  e insere algumas categorias iniciais (seed).
--
--  Convenção de nomes do Flyway:
--    V{numero}__{descricao}.sql
--  Exemplos:
--    V1__create_table_categorias.sql
--    V2__create_table_produtos.sql
--    V3__add_column_imagem_url.sql
--
--  Cada arquivo roda UMA ÚNICA VEZ e é registrado na tabela
--  "flyway_schema_history" para controle de versão.
-- =====================================================================

CREATE TABLE categorias (
    id          BIGSERIAL PRIMARY KEY,
    nome        VARCHAR(100) NOT NULL UNIQUE,
    descricao   TEXT,
    ativo       BOOLEAN NOT NULL DEFAULT TRUE,
    criado_em   TIMESTAMP NOT NULL DEFAULT NOW()
);

-- Seed inicial — categorias prontas para usar
INSERT INTO categorias (nome, descricao) VALUES
    ('Eletrônicos', 'Computadores, celulares, periféricos e gadgets'),
    ('Vestuário',   'Roupas, calçados e acessórios'),
    ('Casa',        'Móveis, decoração e eletrodomésticos'),
    ('Livros',      'Livros físicos e digitais'),
    ('Esportes',    'Artigos esportivos e fitness');
