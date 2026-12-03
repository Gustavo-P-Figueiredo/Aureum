package GusFigue.example.aureum.Lancamento;

import GusFigue.example.aureum.Lancamento.DTO.LancamentoResponseDTO;
import org.springframework.stereotype.Component;

@Component
public class LancamentoMapper {
    public LancamentoResponseDTO toDTO(LancamentoEntity lancamento){
        return new LancamentoResponseDTO(
                lancamento.getId(),
                lancamento.getConta().getId(),
                lancamento.getCategoria().getId(),
                lancamento.getNome(),
                lancamento.getDescricao(),
                lancamento.getValor(),
                lancamento.getRecorrencia(),
                lancamento.getDiaMes(),
                lancamento.getDiaSemana(),
                lancamento.getDataPontual(),
                lancamento.getAtivo()
        );
    }
}
