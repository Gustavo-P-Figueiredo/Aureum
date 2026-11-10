ALTER TABLE conta
    ADD COLUMN usuario_id BIGINT NOT NULL,

    MODIFY COLUMN nome VARCHAR(255) NOT NULL,

    MODIFY COLUMN tipo VARCHAR(255) NOT NULL,

    MODIFY COLUMN saldo_inicial DECIMAL(19,2) NOT NULL,

    MODIFY COLUMN ativo BOOLEAN NOT NULL DEFAULT TRUE,

    ADD CONSTRAINT fk_conta_usuario
        FOREIGN KEY (usuario_id)
        REFERENCES usuario(id),

    ADD INDEX idx_conta_usuario_id (usuario_id);
