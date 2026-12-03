package GusFigue.example.aureum.Lancamento;
import GusFigue.example.aureum.Categoria.CategoriaEntity;
import GusFigue.example.aureum.Conta.ContaEntity;
import GusFigue.example.aureum.Usuario.UsuarioEntity;
import GusFigue.example.aureum.Utils.DiaSemana;
import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.math.BigDecimal;
import java.time.LocalDate;

@Entity(name = "lancamento")
@Table(name = "lancamento")
@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
public class LancamentoEntity {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne
    @JoinColumn(name = "conta_id")
    private ContaEntity conta;

    @ManyToOne
    @JoinColumn(name = "categoria_id")
    private CategoriaEntity categoria; //Através do tipo da categoria será definido se retira ou adiciona valor

    @ManyToOne
    @JoinColumn(name = "usuario_id", nullable = false)
    private UsuarioEntity proprietario;

    private String nome;

    private String descricao;

    @Column(precision = 19, scale = 2)
    private BigDecimal valor;

    @Enumerated(EnumType.STRING)
    private tipoRecorrencia recorrencia;

    private Integer diaMes;

    @Enumerated(EnumType.STRING)
    private DiaSemana diaSemana;

    private LocalDate dataPontual;

    private Boolean ativo;
}
