

ALTER TABLE cliente ADD COLUMN IF NOT EXISTS uuid UUID DEFAULT gen_random_uuid();
ALTER TABLE proprietario ADD COLUMN IF NOT EXISTS uuid UUID DEFAULT gen_random_uuid();
ALTER TABLE imovel ADD COLUMN IF NOT EXISTS uuid UUID DEFAULT gen_random_uuid();
ALTER TABLE contrato ADD COLUMN IF NOT EXISTS uuid UUID DEFAULT gen_random_uuid();