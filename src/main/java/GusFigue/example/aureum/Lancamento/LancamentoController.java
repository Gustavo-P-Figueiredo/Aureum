package GusFigue.example.aureum.Lancamento;

import GusFigue.example.aureum.Lancamento.DTO.CadastrarLancamentoDiarioDTO;
import GusFigue.example.aureum.Lancamento.DTO.CadastrarLancamentoMensalDTO;
import GusFigue.example.aureum.Lancamento.DTO.CadastrarLancamentoPontualDTO;
import GusFigue.example.aureum.Lancamento.DTO.LancamentoResponseDTO;
import jakarta.validation.Valid;
import lombok.AllArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("lancamento")
@AllArgsConstructor
public class LancamentoController {

    private final LancamentoService lancamentoService;

    @PostMapping("diario")
    ResponseEntity<LancamentoResponseDTO> criarLancamentoDiario(@Valid @RequestBody CadastrarLancamentoDiarioDTO dto) {
        LancamentoResponseDTO lancamento = lancamentoService.cadastrarLancamentoDiario(dto);

        return ResponseEntity.status(HttpStatus.CREATED).body(lancamento);
    }

    @PostMapping("mensal")
    ResponseEntity<LancamentoResponseDTO> criarLancamentoMensal(@Valid @RequestBody CadastrarLancamentoMensalDTO dto) {
        LancamentoResponseDTO lancamento = lancamentoService.cadastrarLancamentoMensal(dto);

        return ResponseEntity.status(HttpStatus.CREATED).body(lancamento);
    }

    @PostMapping("pontual")
    ResponseEntity<LancamentoResponseDTO> criarLancamentoPontual(@Valid @RequestBody CadastrarLancamentoPontualDTO dto) {
        LancamentoResponseDTO lancamento = lancamentoService.cadastrarLancamentoPontual(dto);

        return ResponseEntity.status(HttpStatus.CREATED).body(lancamento);
    }
}
