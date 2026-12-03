package GusFigue.example.aureum.Lancamento;

import GusFigue.example.aureum.Categoria.CategoriaEntity;
import GusFigue.example.aureum.Categoria.CategoriaRepository;
import GusFigue.example.aureum.Conta.ContaEntity;
import GusFigue.example.aureum.Conta.ContaRepository;
import GusFigue.example.aureum.Lancamento.DTO.CadastrarLancamentoDiarioDTO;
import GusFigue.example.aureum.Lancamento.DTO.CadastrarLancamentoMensalDTO;
import GusFigue.example.aureum.Lancamento.DTO.CadastrarLancamentoPontualDTO;
import GusFigue.example.aureum.Lancamento.DTO.LancamentoResponseDTO;
import GusFigue.example.aureum.Usuario.UsuarioEntity;
import GusFigue.example.aureum.Utils.ExceptionHandler.CategoriaNaoEncontradaException;
import GusFigue.example.aureum.Utils.ExceptionHandler.ContaNaoEncontradaException;
import GusFigue.example.aureum.Utils.UsuarioAutenticado;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.math.BigDecimal;

//TODO
// Buscar usuário autenticado
// Validar conta e categoria
// Criar lançamento
// Configurar recorrência semanal
// Salvar e retornar DTO

@Service
@RequiredArgsConstructor
public class LancamentoService {
    private final LancamentoRepository lancamentoRepository;

    private final CategoriaRepository categoriaRepository;

    private final ContaRepository contaRepository;

    private final LancamentoMapper lancamentoMapper;

    private final UsuarioAutenticado usuarioAutenticado;

    private LancamentoEntity cadastrarLancamento(String nome,
                                                 String descricao,
                                                 BigDecimal valor) {
        LancamentoEntity lancamento = new LancamentoEntity();

        lancamento.setNome(nome);
        lancamento.setDescricao(descricao);
        lancamento.setValor(valor);
        lancamento.setAtivo(true);

        return lancamento;
    }

    public LancamentoResponseDTO cadastrarLancamentoDiario(CadastrarLancamentoDiarioDTO dto) {
        UsuarioEntity usuarioEntity = usuarioAutenticado.buscarUsuarioAutenticado();

        LancamentoEntity lancamentoEntity = cadastrarLancamento(dto.nome(), dto.descricao(), dto.valor());

            CategoriaEntity categoria = categoriaRepository.findByIdAndProprietario_Id(dto.categoria(), usuarioEntity.getId())
                .orElseThrow(() -> new CategoriaNaoEncontradaException("Categoria não encontrada"));

                if (!categoria.getAtivo()){
                    throw new RuntimeException("Categoria inativa"); //Fazer exception personalizada
                }

            ContaEntity conta = contaRepository.findByIdAndProprietario_Id(dto.conta(), usuarioEntity.getId())
                    .orElseThrow(() -> new ContaNaoEncontradaException("Conta não encontrada"));

                if(!conta.getAtivo()){
                    throw new RuntimeException("Conta inativa");
                }

            lancamentoEntity.setProprietario(usuarioEntity);
            lancamentoEntity.setCategoria(categoria);
            lancamentoEntity.setConta(conta);
            lancamentoEntity.setRecorrencia(tipoRecorrencia.SEMANAL);
            lancamentoEntity.setDiaSemana(dto.diaSemana());

        LancamentoEntity lancamentoDiario = lancamentoRepository.save(lancamentoEntity);

        return lancamentoMapper.toDTO(lancamentoDiario);
    }

    public LancamentoResponseDTO cadastrarLancamentoMensal(CadastrarLancamentoMensalDTO dto) {
        UsuarioEntity usuarioEntity = usuarioAutenticado.buscarUsuarioAutenticado();

        LancamentoEntity lancamentoEntity = cadastrarLancamento(dto.nome(), dto.descricao(), dto.valor());

        CategoriaEntity categoria = categoriaRepository.findByIdAndProprietario_Id(dto.categoria(), usuarioEntity.getId())
                .orElseThrow(() -> new CategoriaNaoEncontradaException("Categoria não encontrada"));

        if (!categoria.getAtivo()){
            throw new RuntimeException("Categoria inativa");
        }

        ContaEntity conta = contaRepository.findByIdAndProprietario_Id(dto.conta(), usuarioEntity.getId())
                .orElseThrow(() -> new ContaNaoEncontradaException("Conta não encontrada"));

        if(!conta.getAtivo()){
            throw new RuntimeException("Conta inativa");
        }

        lancamentoEntity.setProprietario(usuarioEntity);
        lancamentoEntity.setCategoria(categoria);
        lancamentoEntity.setConta(conta);
        lancamentoEntity.setRecorrencia(tipoRecorrencia.MENSAL);
        lancamentoEntity.setDiaMes(dto.diaMes());

        LancamentoEntity lancamentoMensal = lancamentoRepository.save(lancamentoEntity);

        return lancamentoMapper.toDTO(lancamentoMensal);
    }

    public LancamentoResponseDTO cadastrarLancamentoPontual(CadastrarLancamentoPontualDTO dto) {
        UsuarioEntity usuarioEntity = usuarioAutenticado.buscarUsuarioAutenticado();

        LancamentoEntity lancamentoEntity = cadastrarLancamento(dto.nome(), dto.descricao(), dto.valor());

        CategoriaEntity categoria = categoriaRepository.findByIdAndProprietario_Id(dto.categoria(), usuarioEntity.getId())
                .orElseThrow(() -> new CategoriaNaoEncontradaException("Categoria não encontrada"));

        if (!categoria.getAtivo()){
            throw new RuntimeException("Categoria inativa");
        }

        ContaEntity conta = contaRepository.findByIdAndProprietario_Id(dto.conta(), usuarioEntity.getId())
                .orElseThrow(() -> new ContaNaoEncontradaException("Conta não encontrada"));

        if (!conta.getAtivo()){
            throw new RuntimeException("Conta inativa");
        }

        lancamentoEntity.setProprietario(usuarioEntity);
        lancamentoEntity.setCategoria(categoria);
        lancamentoEntity.setConta(conta);
        lancamentoEntity.setRecorrencia(tipoRecorrencia.PONTUAL);
        lancamentoEntity.setDataPontual(dto.pontual());

        LancamentoEntity lancamentoPontual = lancamentoRepository.save(lancamentoEntity);

        return lancamentoMapper.toDTO(lancamentoPontual);
    }
}

