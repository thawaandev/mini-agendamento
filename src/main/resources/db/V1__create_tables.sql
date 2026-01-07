CREATE TABLE tb_agendamento(
    id SERIAL PRIMARY KEY,
    nomeCliente VARCHAR(100) NOT NULL,
    dataAgendamento TIMESTAMP NOT NULL,
    servico VARCHAR(100) NOT NULL,
    ultimaAtualizacao TIMESTAMP NOT NULL DEFAULT NOW(),
    status VARCHAR(20) NOT NULL DEFAULT 'AGENDADO',
    CONSTRAINT chk_status CHECK (status IN ('AGENDADO', 'CONCLUIDO', 'CANCELADO'))
);