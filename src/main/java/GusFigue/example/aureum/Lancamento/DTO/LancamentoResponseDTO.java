package GusFigue.example.aureum.Lancamento.DTO;

import GusFigue.example.aureum.Lancamento.TipoRecorrencia;
import GusFigue.example.aureum.Utils.DiaSemana;

import java.math.BigDecimal;
import java.time.LocalDate;

public record LancamentoResponseDTO(
   Long id,

   long conta,

   Long categoria,

   String nome,

   String descricao,

   BigDecimal valor,

   TipoRecorrencia recorrencia,

   Integer diaMes,

   DiaSemana diaSemana,

   LocalDate dataPontual,

   Boolean ativo
) {}
