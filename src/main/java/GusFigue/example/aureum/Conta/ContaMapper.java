package GusFigue.example.aureum.Conta;

import GusFigue.example.aureum.Conta.DTO.ContaResponseDTO;
import org.springframework.stereotype.Component;

import java.math.BigDecimal;

@Component
public class ContaMapper {

    public ContaResponseDTO toDTO(ContaEntity conta, BigDecimal saldoAtual) {

        return new ContaResponseDTO(
                conta.getId(),
                conta.getNome(),
                conta.getTipo(),
                conta.getSaldoInicial(),
                conta.getAtivo(),
                saldoAtual
        );
    }

}
