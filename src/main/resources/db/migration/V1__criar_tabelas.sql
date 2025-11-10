
CREATE TABLE proprietario (
    id_proprietario SERIAL PRIMARY KEY,
    nome VARCHAR(100) NOT NULL,
    cpf VARCHAR(14) NOT NULL UNIQUE,
    telefone VARCHAR(20),
    email VARCHAR(100)
);


CREATE TABLE cliente (
    id_cliente SERIAL PRIMARY KEY,
    nome VARCHAR(100) NOT NULL,
    cpf VARCHAR(14) NOT NULL UNIQUE,
    telefone VARCHAR(20),
    email VARCHAR(100)
);


CREATE TABLE imovel (
    id_imovel SERIAL PRIMARY KEY,
    endereco VARCHAR(255) NOT NULL,
    tipo VARCHAR(50) NOT NULL,
    valor DECIMAL(12,2) NOT NULL,
    status VARCHAR(50),
    id_proprietario INT NOT NULL,
    CONSTRAINT fk_imovel_proprietario FOREIGN KEY (id_proprietario)
        REFERENCES proprietario (id_proprietario)
        ON DELETE CASCADE
);


CREATE TABLE cliente_imovel (
    id_cliente INT NOT NULL,
    id_imovel INT NOT NULL,
    PRIMARY KEY (id_cliente, id_imovel),
    CONSTRAINT fk_clienteimovel_cliente FOREIGN KEY (id_cliente)
        REFERENCES cliente (id_cliente)
        ON DELETE CASCADE,
    CONSTRAINT fk_clienteimovel_imovel FOREIGN KEY (id_imovel)
        REFERENCES imovel (id_imovel)
        ON DELETE CASCADE
);

CREATE TABLE contrato (
    id_contrato SERIAL PRIMARY KEY,
    data_inicio DATE NOT NULL,
    data_fim DATE,
    tipo_contrato VARCHAR(50) NOT NULL,
    valor_final DECIMAL(12,2) NOT NULL,
    id_imovel INT NOT NULL,
    id_cliente INT NOT NULL,
    CONSTRAINT fk_contrato_imovel FOREIGN KEY (id_imovel)
        REFERENCES imovel (id_imovel)
        ON DELETE CASCADE,
    CONSTRAINT fk_contrato_cliente FOREIGN KEY (id_cliente)
        REFERENCES cliente (id_cliente)
        ON DELETE CASCADE
);
