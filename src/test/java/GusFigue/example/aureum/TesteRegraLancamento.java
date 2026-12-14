package GusFigue.example.aureum;

import GusFigue.example.aureum.Lancamento.LancamentoEntity;
import GusFigue.example.aureum.Lancamento.RegraExecucaoLancamento;
import GusFigue.example.aureum.Lancamento.TipoRecorrencia;
import GusFigue.example.aureum.Utils.DiaSemana;
import org.junit.jupiter.api.Test;

import java.time.LocalDate;

import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

class RegraExecucaoLancamentoTest {

    private final RegraExecucaoLancamento regra =
            new RegraExecucaoLancamento();

    @Test //Esperado true
    void deveExecutarQuandoDiaSemanaForIgualAoCadastrado() {
        LancamentoEntity lancamento = new LancamentoEntity();
        lancamento.setRecorrencia(TipoRecorrencia.SEMANAL);
        lancamento.setDiaSemana(DiaSemana.QUARTA);

        LocalDate data = LocalDate.of(2026, 12, 9);

        assertTrue(regra.deveExecutarHoje(lancamento, data));
    }

    @Test
    void naoDeveExecutarQuandoDiaSemanaForDiferenteDoCadastrado() {
        LancamentoEntity lancamento = new LancamentoEntity();
        lancamento.setRecorrencia(TipoRecorrencia.SEMANAL);
        lancamento.setDiaSemana(DiaSemana.QUARTA);

        LocalDate data = LocalDate.of(2026, 12, 10);

        assertFalse(regra.deveExecutarHoje(lancamento, data));
    }

    @Test
    void deveExecutarQuandoDiaMesForIgualAoCadastrado() {
        LancamentoEntity lancamento = new LancamentoEntity();
        lancamento.setRecorrencia(TipoRecorrencia.MENSAL);
        lancamento.setDiaMes(10);

        LocalDate data = LocalDate.of(2026, 12, 10);

        assertTrue(regra.deveExecutarHoje(lancamento, data));
    }

    @Test
    void naoDeveExecutarQuandoDiaMesForDiferenteDoCadastrado() {
        LancamentoEntity lancamento = new LancamentoEntity();
        lancamento.setRecorrencia(TipoRecorrencia.MENSAL);
        lancamento.setDiaMes(10);

        LocalDate data = LocalDate.of(2026, 12, 11);

        assertFalse(regra.deveExecutarHoje(lancamento, data));
    }

    @Test
    void naoDeveExecutarQuandoMesNaoPossuirDiaCadastrado() {
        LancamentoEntity lancamento = new LancamentoEntity();
        lancamento.setRecorrencia(TipoRecorrencia.MENSAL);
        lancamento.setDiaMes(31);

        LocalDate data = LocalDate.of(2027, 2, 28);

        assertFalse(regra.deveExecutarHoje(lancamento, data));
    }

    @Test
    void deveExecutarQuandoDataPontualForIgualADataAnalisada() {
        LancamentoEntity lancamento = new LancamentoEntity();
        lancamento.setRecorrencia(TipoRecorrencia.PONTUAL);
        lancamento.setDataPontual(LocalDate.of(2027, 1, 15));

        LocalDate data = LocalDate.of(2027, 1, 15);

        assertTrue(regra.deveExecutarHoje(lancamento, data));
    }

    @Test
    void naoDeveExecutarAntesDaDataPontual() {
        LancamentoEntity lancamento = new LancamentoEntity();
        lancamento.setRecorrencia(TipoRecorrencia.PONTUAL);
        lancamento.setDataPontual(LocalDate.of(2027, 1, 15));

        LocalDate data = LocalDate.of(2027, 1, 14);

        assertFalse(regra.deveExecutarHoje(lancamento, data));
    }

    @Test
    void naoDeveExecutarDepoisDaDataPontual() {
        LancamentoEntity lancamento = new LancamentoEntity();
        lancamento.setRecorrencia(TipoRecorrencia.PONTUAL);
        lancamento.setDataPontual(LocalDate.of(2027, 1, 15));

        LocalDate data = LocalDate.of(2027, 1, 16);

        assertFalse(regra.deveExecutarHoje(lancamento, data));
    }
}
