package GusFigue.example.aureum.Conta;

import GusFigue.example.aureum.Conta.DTO.AtualizarContaDTO;
import GusFigue.example.aureum.Conta.DTO.CadastrarContaDTO;
import GusFigue.example.aureum.Conta.DTO.ContaResponseDTO;
import GusFigue.example.aureum.Usuario.UsuarioEntity;
import GusFigue.example.aureum.Utils.ExceptionHandler.ContaNaoEncontradaException;
import GusFigue.example.aureum.Utils.UsuarioAutenticado;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class ContaService {

    private final ContaRepository contaRepository;

    private final UsuarioAutenticado usuarioAutenticado;

    private final ContaMapper contaMapper;

    public ContaResponseDTO cadastrarConta(CadastrarContaDTO dto) {
        ContaEntity contaEntity = new ContaEntity();

        contaEntity.setNome(dto.nome());
        contaEntity.setTipo(dto.tipo());
        contaEntity.setSaldoInicial(dto.saldoInicial());
        contaEntity.setAtivo(true);
        contaEntity.setProprietario(usuarioAutenticado.buscarUsuarioAutenticado());

         ContaEntity contaSalva = contaRepository.save(contaEntity);

         return contaMapper.toDTO(contaSalva);
    }

    public List<ContaResponseDTO> listarConta(ContaResponseDTO dto) {
        UsuarioEntity usuario = usuarioAutenticado.buscarUsuarioAutenticado();

        List<ContaEntity> contas = contaRepository.findAllByProprietario_Id(usuario.getId());

        return contas.stream()
                .map(contaMapper::toDTO)
                .toList();
    }

    public List<ContaResponseDTO> listarContasAtivas(ContaResponseDTO dto) {
        UsuarioEntity usuarioEntity = usuarioAutenticado.buscarUsuarioAutenticado();

        List<ContaEntity> contasAtivas = contaRepository.findAllByProprietario_IdAndAtivoTrue(usuarioEntity.getId());

        return contasAtivas.stream()
                .map(contaMapper::toDTO)
                .toList();
    }

    public ContaResponseDTO buscarConta(Long id) {
        UsuarioEntity usuario = usuarioAutenticado.buscarUsuarioAutenticado();

        ContaEntity contaEntity = contaRepository.findByIdAndProprietario_Id(id, usuario.getId())
            .orElseThrow(() -> new ContaNaoEncontradaException("Conta não encontrada"));

        return contaMapper.toDTO(contaEntity);
    }

    public ContaResponseDTO atualizarConta(AtualizarContaDTO dto, Long id) {
        UsuarioEntity usuarioEntity = usuarioAutenticado.buscarUsuarioAutenticado();

        ContaEntity contaEntity = contaRepository.findByIdAndProprietario_Id(id, usuarioEntity.getId())
                .orElseThrow(() -> new ContaNaoEncontradaException("Conta não encontrada"));

        contaEntity.setNome(dto.nome());
        contaEntity.setTipo(dto.tipo());
        contaEntity.setSaldoInicial(dto.saldoInicial());

        ContaEntity contaAtualizada = contaRepository.save(contaEntity);

        return contaMapper.toDTO(contaAtualizada);
    }

    public ContaResponseDTO inativarConta(Long id) {
        UsuarioEntity usuarioEntity = usuarioAutenticado.buscarUsuarioAutenticado();

        ContaEntity contaEntity = contaRepository.findByIdAndProprietario_Id(id, usuarioEntity.getId())
                .orElseThrow(() -> new ContaNaoEncontradaException("Conta não encontrada"));

        contaEntity.setAtivo(false);

        ContaEntity contaInativada = contaRepository.save(contaEntity);

        return contaMapper.toDTO(contaInativada);
    }

    public ContaResponseDTO ativarConta(Long id) {
        UsuarioEntity usuarioEntity = usuarioAutenticado.buscarUsuarioAutenticado();

        ContaEntity contaEntity = contaRepository.findByIdAndProprietario_Id(id, usuarioEntity.getId())
                .orElseThrow(() -> new ContaNaoEncontradaException("Conta não encontrada"));

        contaEntity.setAtivo(true);

        ContaEntity contaAtivada = contaRepository.save(contaEntity);

        return contaMapper.toDTO(contaAtivada);
    }
}
