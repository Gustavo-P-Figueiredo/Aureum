package GusFigue.example.aureum.Lancamento;

import GusFigue.example.aureum.Utils.DiaSemana;
import org.springframework.stereotype.Component;

import java.time.LocalDate;
import java.util.Objects;

@Component
public class RegraExecucaoLancamento {

    public boolean deveExecutarHoje(LancamentoEntity lancamento, LocalDate data) {

        return switch (lancamento.getRecorrencia()) {

            case PONTUAL ->
                    Objects.equals(lancamento.getDataPontual(), data);

            case SEMANAL ->
                    Objects.equals(lancamento.getDiaSemana(), chamarDiaSemana(data));

            case MENSAL ->
                    Objects.equals(lancamento.getDiaMes(), data.getDayOfMonth());
        };
    }

    private DiaSemana chamarDiaSemana(LocalDate data) {
        return switch (data.getDayOfWeek().getValue()) {
            case 1 -> DiaSemana.SEGUNDA;
            case 2 -> DiaSemana.TERCA;
            case 3 -> DiaSemana.QUARTA;
            case 4 -> DiaSemana.QUINTA;
            case 5 -> DiaSemana.SEXTA;
            case 6 -> DiaSemana.SABADO;
            case 7 -> DiaSemana.DOMINGO;
            default -> throw new IllegalStateException("Dia da semana inválido");
        };
    }
}
