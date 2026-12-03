DROP TABLE renda;

CREATE TABLE lancamento (
                       id BIGINT NOT NULL AUTO_INCREMENT,
                       conta_id BIGINT,
                       categoria_id BIGINT,
                       usuario_id BIGINT,
                       nome VARCHAR(255),
                       descricao VARCHAR(255),
                       valor DECIMAL(19,2),
                       recorrencia VARCHAR(255),
                       dia_mes INT,
                       dia_semana VARCHAR(255),
                       data_pontual DATE,
                       ativo BOOLEAN,
                       PRIMARY KEY (id),

                       INDEX idx_lancamento_conta_id (conta_id),
                       INDEX idx_lancamento_categoria_id (categoria_id),

                       CONSTRAINT fk_lancamento_conta
                           FOREIGN KEY (conta_id) REFERENCES conta(id),

                       CONSTRAINT fk_lancamento_categoria
                           FOREIGN KEY (categoria_id) REFERENCES categoria(id),

                       CONSTRAINT fk_lancamento_usuario
                           FOREIGN KEY (usuario_id) REFERENCES usuario(id)
)