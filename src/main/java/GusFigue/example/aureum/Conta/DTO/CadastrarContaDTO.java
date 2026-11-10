package GusFigue.example.aureum.Conta.DTO;

import GusFigue.example.aureum.Conta.TipoConta;
import jakarta.validation.constraints.*;

import java.math.BigDecimal;

public record CadastrarContaDTO(
        @NotBlank
        @Size(max = 255)
        String nome,

        TipoConta tipo,

        @NotNull
        @Digits(integer = 17, fraction = 2)
        BigDecimal saldoInicial
) {}
