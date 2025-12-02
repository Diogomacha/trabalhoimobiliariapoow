INSERT INTO usuario (uuid, email, senha, permissao)
VALUES (
    gen_random_uuid(),
    'diogo@email.com',
    '$2a$10$7QVkUSsfx8bVsgcF6edS3.uNAdidGAA04R3RLzqS6eS5LQu1JfZ7.',
    'ADMIN'
);