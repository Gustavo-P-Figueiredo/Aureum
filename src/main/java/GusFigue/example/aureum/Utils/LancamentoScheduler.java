package GusFigue.example.aureum.Utils;

import GusFigue.example.aureum.Lancamento.LancamentoEntity;
import GusFigue.example.aureum.Lancamento.LancamentoRepository;
import GusFigue.example.aureum.Lancamento.LancamentoService;
import GusFigue.example.aureum.Lancamento.RegraExecucaoLancamento;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.scheduling.annotation.Scheduled;
import org.springframework.stereotype.Component;

import java.time.LocalDate;
import java.time.ZoneId;
import java.util.List;

@Component
@RequiredArgsConstructor
@Slf4j
public class LancamentoScheduler {

    private final LancamentoRepository lancamentoRepository;
    private final RegraExecucaoLancamento regraExecucaoLancamento;
    private final LancamentoService lancamentoService;

    private static final ZoneId Zona_Brasil = ZoneId.of("America/Sao_Paulo");

    @Scheduled(cron = "0 * * * * *", zone = "America/Sao_Paulo")
    public void processarLancamentoProgramados() {

        LocalDate hoje = LocalDate.now(Zona_Brasil);

        log.info("Iniciando processamento de lançamentos. Data: {}", hoje);

        List<LancamentoEntity> lancamentos =
                lancamentoRepository.findAllByAtivoTrue();

        log.info("Lançamentos ativos encontrados: {}", lancamentos.size());

        for (LancamentoEntity lancamento : lancamentos) {

            boolean programado = regraExecucaoLancamento
                    .deveExecutarHoje(lancamento, hoje);

            log.info(
                    "Lançamento ID: {} | Recorrência: {} | Programado hoje: {}",
                    lancamento.getId(),
                    lancamento.getRecorrencia(),
                    programado
            );

            if (!programado) {
                continue;
            }

            try {
                lancamentoService.executarLancamentoAutomatico(
                        lancamento.getId(), hoje);

                log.info("Lançamento {} executado com sucesso.",
                        lancamento.getId());

            } catch (RuntimeException e) {
                log.error(
                        "Falha ao executar lançamento {}: {}",
                        lancamento.getId(),
                        e.getMessage(),
                        e
                );
            }
        }
    }

    public void executarProcessamentoManual() {
        processarLancamentoProgramados();
    }
}
