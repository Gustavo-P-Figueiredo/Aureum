package GusFigue.example.aureum.Movimentacao;

import GusFigue.example.aureum.Categoria.TipoCategoria;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import java.math.BigDecimal;
import java.time.LocalDate;

public interface MovimentacaoRepository extends JpaRepository<MovimentacaoEntity, Long> {

    boolean existsByLancamento_IdAndDataExecucao(Long lancamentoId, LocalDate dataExecucao);

    @Query(value = """
                SELECT COALESCE(SUM(
                    CASE
                        WHEN m.tipo = :tipoRenda THEN m.valor
                        WHEN m.tipo = :tipoDespesa THEN -m.valor
                        ELSE 0
                    END
                    ), 0
                )
                FROM movimentacao m
                WHERE m.conta.id = :contaId
            """)

    BigDecimal calcularSaldoMovimentacoes(
      @Param("contaId") Long contaId,
      @Param("tipoRenda") TipoCategoria tipoRenda,
      @Param("tipoDespesa") TipoCategoria tipoDespesa
      );
}
