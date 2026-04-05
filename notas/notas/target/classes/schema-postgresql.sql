CREATE TABLE IF NOT EXISTS nota (
    id UUID PRIMARY KEY DEFAULT gen_random_uuid(),
    numero VARCHAR(50),
    fornecedor_nome VARCHAR(100),
    fornecedor_documento VARCHAR(20),
    valor NUMERIC(10,2)
);