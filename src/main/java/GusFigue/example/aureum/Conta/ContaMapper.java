package GusFigue.example.aureum.Conta;

import GusFigue.example.aureum.Conta.DTO.ContaResponseDTO;
import org.springframework.stereotype.Component;

@Component
public class ContaMapper {

    public ContaResponseDTO toDTO(ContaEntity conta) {
        return new ContaResponseDTO(
                conta.getId(),
                conta.getNome(),
                conta.getTipo(),
                conta.getSaldoInicial(),
                conta.getAtivo()
        );
    }

}
