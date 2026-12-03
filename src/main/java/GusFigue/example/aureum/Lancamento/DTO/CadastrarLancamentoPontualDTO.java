package GusFigue.example.aureum.Lancamento.DTO;

import jakarta.validation.constraints.*;

import java.math.BigDecimal;
import java.time.LocalDate;

public record CadastrarLancamentoPontualDTO(
        @NotBlank
        @Size(max = 100)
        String nome,

        @NotNull
        long conta,

        @NotNull
        long categoria,

        @Size(max = 300)
        String descricao,

        @NotNull
        @DecimalMin(value = "0.01")
        @Digits(integer = 17, fraction = 2)
        BigDecimal valor,

        @NotNull
        LocalDate pontual
) {}
