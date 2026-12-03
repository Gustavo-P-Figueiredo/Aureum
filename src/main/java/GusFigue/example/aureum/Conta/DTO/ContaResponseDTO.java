package GusFigue.example.aureum.Conta.DTO;

import GusFigue.example.aureum.Conta.TipoConta;

import java.math.BigDecimal;

public record ContaResponseDTO(
        Long id,

        String nome,

        TipoConta tipo,

        BigDecimal saldoInicial,

        Boolean ativo,

        BigDecimal saldoAtual
) {}
