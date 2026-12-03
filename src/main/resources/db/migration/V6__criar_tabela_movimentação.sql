CREATE TABLE movimentacao (

                              id BIGINT NOT NULL AUTO_INCREMENT,

                              lancamento_id BIGINT NOT NULL,
                              conta_id BIGINT NOT NULL,

                              valor DECIMAL(19,2) NOT NULL,
                              tipo VARCHAR(255) NOT NULL,
                              data_execucao DATE NOT NULL,

                              CONSTRAINT pk_movimentacao
                                  PRIMARY KEY (id),

                              CONSTRAINT uk_movimentacao_lancamento_data
                                  UNIQUE (lancamento_id, data_execucao),

                              INDEX idx_movimentacao_conta_id (conta_id),

                              CONSTRAINT fk_movimentacao_lancamento
                                  FOREIGN KEY (lancamento_id)
                                      REFERENCES lancamento(id),

                              CONSTRAINT fk_movimentacao_conta
                                  FOREIGN KEY (conta_id)
                                      REFERENCES conta(id)

);