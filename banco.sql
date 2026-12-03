CREATE TABLE tb_contatos (
    id SERIAL PRIMARY KEY,
    nome VARCHAR(100) NOT NULL,
    email VARCHAR(100),
    celular VARCHAR(20)
);

CREATE TABLE tb_locais (
    id SERIAL PRIMARY KEY,
    nome VARCHAR(100) NOT NULL,
    endereco VARCHAR(200),
    nome_responsavel VARCHAR(100),
    celular_responsavel VARCHAR(20),
    email_responsavel VARCHAR(100)
);

CREATE TABLE tb_compromissos (
    id SERIAL PRIMARY KEY,
    id_contato INT NOT NULL,
    id_local INT NOT NULL,
    data VARCHAR(20) NOT NULL,
    hora VARCHAR(10) NOT NULL,
    observacao TEXT,
    CONSTRAINT fk_compromisso_contato FOREIGN KEY (id_contato) REFERENCES tb_contatos(id) ON DELETE CASCADE,
    CONSTRAINT fk_compromisso_local FOREIGN KEY (id_local) REFERENCES tb_locais(id) ON DELETE CASCADE
);
