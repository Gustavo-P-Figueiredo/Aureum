package GusFigue.example.aureum.Conta;

import GusFigue.example.aureum.Categoria.tipoCategoria;
import GusFigue.example.aureum.Conta.DTO.AtualizarContaDTO;
import GusFigue.example.aureum.Conta.DTO.CadastrarContaDTO;
import GusFigue.example.aureum.Conta.DTO.ContaResponseDTO;
import GusFigue.example.aureum.Movimentacao.MovimentacaoEntity;
import GusFigue.example.aureum.Movimentacao.MovimentacaoRepository;
import GusFigue.example.aureum.Usuario.UsuarioEntity;
import GusFigue.example.aureum.Utils.ExceptionHandler.ContaNaoEncontradaException;
import GusFigue.example.aureum.Utils.UsuarioAutenticado;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.math.BigDecimal;
import java.util.List;

@Service
@RequiredArgsConstructor
public class ContaService {

    private final ContaRepository contaRepository;

    private final UsuarioAutenticado usuarioAutenticado;

    private final ContaMapper contaMapper;

    private final MovimentacaoRepository movimentacaoRepository;

    private BigDecimal calcularSaldoAtual(ContaEntity conta) {
        BigDecimal totalMovimentacao =
                movimentacaoRepository.calcularSaldoMovimentacoes(
                        conta.getId(),
                        tipoCategoria.RENDA,
                        tipoCategoria.DESPESA);

        return conta.getSaldoInicial().add(totalMovimentacao);
    }

    private ContaResponseDTO toResponseDTO(ContaEntity conta) {

        BigDecimal saldoAtual = calcularSaldoAtual(conta);

        return contaMapper.toDTO(conta, saldoAtual);
    }

    public ContaResponseDTO cadastrarConta(CadastrarContaDTO dto) {
        ContaEntity contaEntity = new ContaEntity();

        contaEntity.setNome(dto.nome());
        contaEntity.setTipo(dto.tipo());
        contaEntity.setSaldoInicial(dto.saldoInicial());
        contaEntity.setAtivo(true);
        contaEntity.setProprietario(usuarioAutenticado.buscarUsuarioAutenticado());

         ContaEntity contaSalva = contaRepository.save(contaEntity);

         return toResponseDTO(contaSalva);
    }

    public List<ContaResponseDTO> listarConta() {
        UsuarioEntity usuario = usuarioAutenticado.buscarUsuarioAutenticado();

        List<ContaEntity> contas = contaRepository.findAllByProprietario_Id(usuario.getId());

        return contas.stream()
                .map(this::toResponseDTO)
                .toList();
    }

    public List<ContaResponseDTO> listarContasAtivas() {
        UsuarioEntity usuarioEntity = usuarioAutenticado.buscarUsuarioAutenticado();

        List<ContaEntity> contasAtivas = contaRepository.findAllByProprietario_IdAndAtivoTrue(usuarioEntity.getId());

        return contasAtivas.stream()
                .map(this::toResponseDTO)
                .toList();
    }

    public ContaResponseDTO buscarConta(Long id) {
        UsuarioEntity usuario = usuarioAutenticado.buscarUsuarioAutenticado();

        ContaEntity contaEntity = contaRepository.findByIdAndProprietario_Id(id, usuario.getId())
            .orElseThrow(() -> new ContaNaoEncontradaException("Conta não encontrada"));

        return toResponseDTO(contaEntity);
    }

    public ContaResponseDTO atualizarConta(AtualizarContaDTO dto, Long id) {
        UsuarioEntity usuarioEntity = usuarioAutenticado.buscarUsuarioAutenticado();

        ContaEntity contaEntity = contaRepository.findByIdAndProprietario_Id(id, usuarioEntity.getId())
                .orElseThrow(() -> new ContaNaoEncontradaException("Conta não encontrada"));

        contaEntity.setNome(dto.nome());
        contaEntity.setTipo(dto.tipo());

        ContaEntity contaAtualizada = contaRepository.save(contaEntity);

        return toResponseDTO(contaAtualizada);
    }

    public ContaResponseDTO inativarConta(Long id) {
        UsuarioEntity usuarioEntity = usuarioAutenticado.buscarUsuarioAutenticado();

        ContaEntity contaEntity = contaRepository.findByIdAndProprietario_Id(id, usuarioEntity.getId())
                .orElseThrow(() -> new ContaNaoEncontradaException("Conta não encontrada"));

        contaEntity.setAtivo(false);

        ContaEntity contaInativada = contaRepository.save(contaEntity);

        return toResponseDTO(contaInativada);
    }

    public ContaResponseDTO ativarConta(Long id) {
        UsuarioEntity usuarioEntity = usuarioAutenticado.buscarUsuarioAutenticado();

        ContaEntity contaEntity = contaRepository.findByIdAndProprietario_Id(id, usuarioEntity.getId())
                .orElseThrow(() -> new ContaNaoEncontradaException("Conta não encontrada"));

        contaEntity.setAtivo(true);

        ContaEntity contaAtivada = contaRepository.save(contaEntity);

        return toResponseDTO(contaAtivada);
    }
}
