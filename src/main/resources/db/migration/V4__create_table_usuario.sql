CREATE EXTENSION IF NOT EXISTS "uuid-ossp";

CREATE TABLE usuario (
                         id BIGSERIAL PRIMARY KEY,
                         uuid UUID UNIQUE NOT NULL DEFAULT gen_random_uuid(),

                         email VARCHAR(100) UNIQUE NOT NULL,
                         senha VARCHAR(255) NOT NULL,
                         permissao VARCHAR(50) NOT NULL DEFAULT 'USER'
);