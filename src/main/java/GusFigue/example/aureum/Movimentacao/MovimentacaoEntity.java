package GusFigue.example.aureum.Movimentacao;

import GusFigue.example.aureum.Categoria.CategoriaEntity;
import GusFigue.example.aureum.Categoria.tipoCategoria;
import GusFigue.example.aureum.Conta.ContaEntity;
import GusFigue.example.aureum.Lancamento.LancamentoEntity;
import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.math.BigDecimal;
import java.time.LocalDate;

@Entity(name = "movimentacao")
@Table(name = "movimentacao")
@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
public class MovimentacaoEntity {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "lancamento_id", nullable = false)
    private LancamentoEntity lancamento;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "conta_id", nullable = false)
    private ContaEntity conta;

    @Column(nullable = false, precision = 19, scale = 2)
    private BigDecimal valor;

    @Enumerated(EnumType.STRING)
    private tipoCategoria tipo;

    private LocalDate dataExecucao;
}
