INSERT INTO usuario (uuid, email, senha, permissao)
VALUES (
    gen_random_uuid(),
    'admin@admin.com',
    '$2a$12$aBZc46tQxWV3UWJuxS3zaOQWlbOG.1SyizKkvPOGKrpSJGomwn/HC',
    'ADMIN'
);