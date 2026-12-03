package GusFigue.example.aureum.Lancamento.DTO;

import GusFigue.example.aureum.Lancamento.tipoRecorrencia;
import GusFigue.example.aureum.Utils.DiaSemana;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import jakarta.validation.constraints.Digits;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;

import java.math.BigDecimal;
import java.time.LocalDate;

public record AtualizarLancamentoDTO(
        @NotBlank
        @Size(max = 100)
        String nome,

        @NotNull
        Long conta,

        @NotNull
        Long categoria,

        @Size(max = 300)
        String descricao,

        @NotNull
        @Digits(integer = 17, fraction = 2)
        BigDecimal valor,

        @NotNull
        tipoRecorrencia recorrencia,

        @Enumerated(EnumType.STRING)
        @NotNull
        DiaSemana diaSemana,

        @NotNull
        Integer diaMes,

        @NotNull
        LocalDate pontual
) {}
