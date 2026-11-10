package GusFigue.example.aureum.Conta;

import GusFigue.example.aureum.Conta.DTO.AtualizarContaDTO;
import GusFigue.example.aureum.Conta.DTO.CadastrarContaDTO;
import GusFigue.example.aureum.Conta.DTO.ContaResponseDTO;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/contas")
@RequiredArgsConstructor
public class ContaController {

    private final ContaService contaService;

    @PostMapping
    public ResponseEntity<ContaResponseDTO> criarConta(@Valid @RequestBody CadastrarContaDTO dto) {
        ContaResponseDTO conta = contaService.cadastrarConta(dto);

        return ResponseEntity.status(HttpStatus.CREATED).body(conta);
    }

    @GetMapping
    public List<ContaResponseDTO> listarContasAtivas(ContaResponseDTO dto) {
        List<ContaResponseDTO> contas = contaService.listarContasAtivas(dto);

        return ResponseEntity.ok(contas).getBody();
    }

    @GetMapping("/inativas")
    public List<ContaResponseDTO> listarContas(ContaResponseDTO dto) {
        List<ContaResponseDTO> contas = contaService.listarConta(dto);

        return ResponseEntity.ok(contas).getBody();
    }

    @GetMapping("/{id}")
    public ResponseEntity<ContaResponseDTO> buscarConta(@PathVariable long id) {
        ContaResponseDTO conta = contaService.buscarConta(id);

        return ResponseEntity.ok(conta);
    }

    @PutMapping("/{id}")
    public ResponseEntity<ContaResponseDTO> atualizarConta(@Valid @RequestBody AtualizarContaDTO dto, @PathVariable Long id) {
        ContaResponseDTO contaAtualizada = contaService.atualizarConta(dto, id);

        return ResponseEntity.ok(contaAtualizada);
    }

    @PatchMapping("/inativar/{id}")
    public ResponseEntity<String> inativarConta(@PathVariable Long id) {
        ContaResponseDTO conta = contaService.inativarConta(id);

        return ResponseEntity.ok("Conta inativada com sucesso");
    }

    @PatchMapping("/ativar/{id}")
    public ResponseEntity<String> ativarConta(@PathVariable Long id) {
        ContaResponseDTO conta = contaService.ativarConta(id);

        return ResponseEntity.ok("Conta ativada com sucesso");
    }
}
