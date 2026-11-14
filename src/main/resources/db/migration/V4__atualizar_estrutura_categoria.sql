ALTER TABLE categoria
    ADD COLUMN usuario_id BIGINT NOT NULL,

    ADD CONSTRAINT fk_categoria_usuario
        FOREIGN KEY (usuario_id)
        REFERENCES usuario(id),

    ADD INDEX idx_categoria_usuario_id (usuario_id);