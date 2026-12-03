package GusFigue.example.aureum.Lancamento.DTO;

import jakarta.validation.constraints.*;

import java.math.BigDecimal;

public record CadastrarLancamentoMensalDTO(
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

    @NotNull
    @Min(1)
    @Max(31)
    Integer diaMes
) {}
