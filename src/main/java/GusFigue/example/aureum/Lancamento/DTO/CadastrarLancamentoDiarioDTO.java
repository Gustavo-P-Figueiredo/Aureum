package GusFigue.example.aureum.Lancamento.DTO;

import GusFigue.example.aureum.Utils.DiaSemana;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import jakarta.validation.constraints.*;

import java.math.BigDecimal;

public record CadastrarLancamentoDiarioDTO(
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
        @DecimalMin(value = "0.01")
        @Digits(integer = 17, fraction = 2)
        BigDecimal valor,

        @Enumerated(EnumType.STRING)
        @NotNull
        DiaSemana diaSemana
) {}
