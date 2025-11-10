

WITH

prop1 AS (
INSERT INTO proprietario (nome, cpf, telefone, email)
VALUES ('João Silva', '111.111.111-11', '(55) 91111-1111', 'joao.silva@email.com')
    RETURNING id_proprietario
    ),
    prop2 AS (
INSERT INTO proprietario (nome, cpf, telefone, email)
VALUES ('Maria Oliveira', '222.222.222-22', '(55) 92222-2222', 'maria.oliveira@email.com')
    RETURNING id_proprietario
    ),


    cli1 AS (
INSERT INTO cliente (nome, cpf, telefone, email)
VALUES ('Carlos Pereira', '333.333.333-33', '(55) 93333-3333', 'carlos.pereira@email.com')
    RETURNING id_cliente
    ),
    cli2 AS (
INSERT INTO cliente (nome, cpf, telefone, email)
VALUES ('Ana Souza', '444.444.444-44', '(55) 94444-4444', 'ana.souza@email.com')
    RETURNING id_cliente
    ),
    cli3 AS (
INSERT INTO cliente (nome, cpf, telefone, email)
VALUES ('Bruno Costa', '555.555.555-55', '(55) 95555-5555', 'bruno.costa@email.com')
    RETURNING id_cliente
    ),


    im1 AS (
INSERT INTO imovel (endereco, tipo, valor, status, id_proprietario)
VALUES ('Rua das Flores, 123, Apto 101, Centro', 'Apartamento', 1500.00, 'DISPONIVEL', (SELECT id_proprietario FROM prop1))
    RETURNING id_imovel
    ),
    im2 AS (
INSERT INTO imovel (endereco, tipo, valor, status, id_proprietario)
VALUES ('Avenida Central, 456, Casa, Bairro Norte', 'Casa', 2500.00, 'ALUGADO', (SELECT id_proprietario FROM prop1))
    RETURNING id_imovel
    ),
    im3 AS (
INSERT INTO imovel (endereco, tipo, valor, status, id_proprietario)
VALUES ('Rua do Comércio, 789, Sala 202', 'Comercial', 350000.00, 'VENDIDO', (SELECT id_proprietario FROM prop2))
    RETURNING id_imovel
    ),
    im4 AS (
INSERT INTO imovel (endereco, tipo, valor, status, id_proprietario)
VALUES ('Avenida Beira Mar, 321, Apto 505', 'Apartamento', 500000.00, 'DISPONIVEL', (SELECT id_proprietario FROM prop2))
    RETURNING id_imovel
    ),


    cont1 AS (
INSERT INTO contrato (data_inicio, data_fim, tipo_contrato, valor_final, id_imovel, id_cliente, ativo)
VALUES
    ('2024-01-15', '2025-01-14', 'Aluguel', 2500.00, (SELECT id_imovel FROM im2), (SELECT id_cliente FROM cli1), TRUE)
    ),
    cont2 AS (
INSERT INTO contrato (data_inicio, tipo_contrato, valor_final, id_imovel, id_cliente, ativo)
VALUES
    ('2024-03-10', 'Venda', 350000.00, (SELECT id_imovel FROM im3), (SELECT id_cliente FROM cli2), FALSE)
    )


INSERT INTO cliente_imovel (id_cliente, id_imovel)
VALUES
    ((SELECT id_cliente FROM cli3), (SELECT id_imovel FROM im1)),
    ((SELECT id_cliente FROM cli3), (SELECT id_imovel FROM im4)),
    ((SELECT id_cliente FROM cli1), (SELECT id_imovel FROM im1));