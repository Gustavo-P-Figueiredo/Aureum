package GusFigue.example.aureum.Categoria;

import GusFigue.example.aureum.Usuario.UsuarioEntity;
import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Entity(name = "categoria")
@Table(name = "categoria")
@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
public class CategoriaEntity {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String nome;

    private String descricao;

    @Enumerated(EnumType.STRING)
    private tipoCategoria tipo;

    private Boolean ativo;

    @ManyToOne()
    @JoinColumn(name = "usuario_id", nullable = false)
    private UsuarioEntity proprietario;
}
