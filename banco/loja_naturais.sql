CREATE DATABASE IF NOT EXISTS loja_naturais
    CHARACTER SET utf8mb4
    COLLATE utf8mb4_unicode_ci;

USE loja_naturais;

CREATE TABLE IF NOT EXISTS produtos (
    id_produto INT NOT NULL AUTO_INCREMENT,
    nome VARCHAR(100) NOT NULL,
    categoria VARCHAR(50) NOT NULL,
    preco_venda DECIMAL(10,2) NOT NULL,
    quantidade_estoque INT NOT NULL DEFAULT 0,
    PRIMARY KEY (id_produto),
    CONSTRAINT chk_produtos_preco CHECK (preco_venda >= 0),
    CONSTRAINT chk_produtos_qtd CHECK (quantidade_estoque >= 0)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_unicode_ci;
