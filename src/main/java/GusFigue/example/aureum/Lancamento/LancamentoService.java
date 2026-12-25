package GusFigue.example.aureum.Lancamento;

import GusFigue.example.aureum.Categoria.CategoriaEntity;
import GusFigue.example.aureum.Categoria.CategoriaRepository;
import GusFigue.example.aureum.Conta.ContaEntity;
import GusFigue.example.aureum.Conta.ContaRepository;
import GusFigue.example.aureum.Lancamento.DTO.CadastrarLancamentoDiarioDTO;
import GusFigue.example.aureum.Lancamento.DTO.CadastrarLancamentoMensalDTO;
import GusFigue.example.aureum.Lancamento.DTO.CadastrarLancamentoPontualDTO;
import GusFigue.example.aureum.Lancamento.DTO.LancamentoResponseDTO;
import GusFigue.example.aureum.Movimentacao.MovimentacaoEntity;
import GusFigue.example.aureum.Movimentacao.MovimentacaoRepository;
import GusFigue.example.aureum.Usuario.UsuarioEntity;
import GusFigue.example.aureum.Utils.ExceptionHandler.CategoriaNaoEncontradaException;
import GusFigue.example.aureum.Utils.ExceptionHandler.ContaNaoEncontradaException;
import GusFigue.example.aureum.Utils.UsuarioAutenticado;
import jakarta.transaction.Transactional;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.math.BigDecimal;
import java.time.LocalDate;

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

    private final MovimentacaoRepository movimentacaoRepository;

    private final LancamentoMapper lancamentoMapper;

    private final UsuarioAutenticado usuarioAutenticado;

    private final RegraExecucaoLancamento regraExecucaoLancamento;

    @Transactional
    public void executarLancamento(Long id) {
        UsuarioEntity usuarioEntity = usuarioAutenticado.buscarUsuarioAutenticado();

        LancamentoEntity lancamento = lancamentoRepository.findByIdAndProprietario_Id(id, usuarioEntity.getId())
                .orElseThrow(() -> new RuntimeException("Lançamento não encontrado")); //Fazer exception personalizada

        processarLancamento(lancamento, LocalDate.now());
    }

    @Transactional
    public void executarLancamentoAutomatico(Long id, LocalDate dataExecucao) {
        LancamentoEntity lancamento = lancamentoRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Lançamento não encontrado")); //Fazer exception personalizada

        processarLancamento(lancamento, dataExecucao);
    }

    private void processarLancamento(LancamentoEntity lancamento, LocalDate hoje) {

        if(!Boolean.TRUE.equals(lancamento.getAtivo())) {
            throw new IllegalStateException("Lançamento inativo");
        }

        if (!Boolean.TRUE.equals(lancamento.getConta().getAtivo())) {
            throw new IllegalStateException("Conta vinculada ao lançamento está inativa");
        }

        if (!Boolean.TRUE.equals(lancamento.getCategoria().getAtivo())) {
            throw new IllegalStateException("Categoria vinculada ao lançamento está inativa");
        }

        if(!regraExecucaoLancamento.deveExecutarHoje(lancamento, hoje)) {
            throw new IllegalStateException("Lançamento não está programado para hoje");
        }

        if(movimentacaoRepository.existsByLancamento_IdAndDataExecucao(lancamento.getId(), hoje)) {
            throw new IllegalStateException("Lançamento já executado nessa data");
        }

        MovimentacaoEntity movimentacao = new MovimentacaoEntity();

        movimentacao.setLancamento(lancamento);
        movimentacao.setConta(lancamento.getConta());
        movimentacao.setValor(lancamento.getValor());
        movimentacao.setTipo(lancamento.getCategoria().getTipo());
        movimentacao.setDataExecucao(hoje);

        movimentacaoRepository.save(movimentacao);
    }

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
            lancamentoEntity.setRecorrencia(TipoRecorrencia.SEMANAL);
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
        lancamentoEntity.setRecorrencia(TipoRecorrencia.MENSAL);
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
        lancamentoEntity.setRecorrencia(TipoRecorrencia.PONTUAL);
        lancamentoEntity.setDataPontual(dto.pontual());

        LancamentoEntity lancamentoPontual = lancamentoRepository.save(lancamentoEntity);

        return lancamentoMapper.toDTO(lancamentoPontual);
    }
}

