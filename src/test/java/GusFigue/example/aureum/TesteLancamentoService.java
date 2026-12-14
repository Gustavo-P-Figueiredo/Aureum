package GusFigue.example.aureum;

import GusFigue.example.aureum.Categoria.CategoriaEntity;
import GusFigue.example.aureum.Categoria.CategoriaRepository;
import GusFigue.example.aureum.Categoria.TipoCategoria;
import GusFigue.example.aureum.Conta.ContaEntity;
import GusFigue.example.aureum.Conta.ContaRepository;
import GusFigue.example.aureum.Lancamento.*;
import GusFigue.example.aureum.Movimentacao.MovimentacaoEntity;
import GusFigue.example.aureum.Movimentacao.MovimentacaoRepository;
import GusFigue.example.aureum.Usuario.UsuarioEntity;
import GusFigue.example.aureum.Utils.UsuarioAutenticado;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.ArgumentCaptor;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.ArgumentMatchers.eq;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
class TesteLancamentoService {
    @Mock
    private LancamentoRepository lancamentoRepository;

    @Mock
    private CategoriaRepository categoriaRepository;

    @Mock
    private ContaRepository contaRepository;

    @Mock
    private LancamentoMapper lancamentoMapper;

    @Mock
    private UsuarioAutenticado usuarioAutenticado;

    @Mock
    private MovimentacaoRepository movimentacaoRepository;

    @Mock
    private RegraExecucaoLancamento regraExecucaoLancamento;

    @InjectMocks
    private LancamentoService lancamentoService;

    private UsuarioEntity usuario;
    private ContaEntity conta;
    private CategoriaEntity categoria;
    private LancamentoEntity lancamento;

    @BeforeEach
    void configurar() {

        usuario = new UsuarioEntity();
        usuario.setId(1L);

        conta = new ContaEntity();
        conta.setId(10L);
        conta.setAtivo(true);

        categoria = new CategoriaEntity();
        categoria.setId(20L);
        categoria.setAtivo(true);
        categoria.setTipo(TipoCategoria.DESPESA);

        lancamento = new LancamentoEntity();
        lancamento.setId(30L);
        lancamento.setProprietario(usuario);
        lancamento.setConta(conta);
        lancamento.setCategoria(categoria);
        lancamento.setValor(new BigDecimal("150.00"));
        lancamento.setAtivo(true);
        lancamento.setRecorrencia(TipoRecorrencia.PONTUAL);
        lancamento.setDataPontual(LocalDate.now());

        when(usuarioAutenticado.buscarUsuarioAutenticado())
                .thenReturn(usuario);

        when(lancamentoRepository.findByIdAndProprietario_Id(30L, 1L))
                .thenReturn(Optional.of(lancamento));
    }

    @Test
    void deveExecutarLancamentoComSucesso() {

        lancamentoService.executarLancamento(30L);

        verify(movimentacaoRepository, times(1))
                .save(any(MovimentacaoEntity.class));
    }

    @Test
    void naoDeveExecutarQuandoLancamentoNaoForEncontrado() {

        when(lancamentoRepository.findByIdAndProprietario_Id(30L, 1L))
                .thenReturn(Optional.empty());

        assertThrows(RuntimeException.class, () ->
                lancamentoService.executarLancamento(30L)
        );

        verify(movimentacaoRepository, never())
                .save(any(MovimentacaoEntity.class));
    }

    @Test
    void naoDeveExecutarQuandoLancamentoEstiverInativo() {

        lancamento.setAtivo(false);

        assertThrows(IllegalStateException.class, () ->
                lancamentoService.executarLancamento(30L)
        );

        verify(movimentacaoRepository, never())
                .save(any(MovimentacaoEntity.class));
    }

    @Test
    void naoDeveExecutarQuandoNaoEstiverProgramadoParaHoje() {

        when(regraExecucaoLancamento.deveExecutarHoje(
                eq(lancamento), any(LocalDate.class)))
                .thenReturn(false);

        assertThrows(IllegalStateException.class, () ->
                lancamentoService.executarLancamento(30L)
        );

        verify(movimentacaoRepository, never())
                .save(any(MovimentacaoEntity.class));
    }

    @Test
    void naoDeveExecutarLancamentoDuplicado() {

        when(lancamentoRepository.findByIdAndProprietario_Id(30L, 1L))
                .thenReturn(Optional.of(lancamento));

        when(regraExecucaoLancamento.deveExecutarHoje(
                eq(lancamento), any(LocalDate.class)))
                .thenReturn(true);

        when(movimentacaoRepository.existsByLancamento_IdAndDataExecucao(
                eq(30L), any(LocalDate.class)))
                .thenReturn(true);

        assertThrows(IllegalStateException.class,
                () -> lancamentoService.executarLancamento(30L));

        verify(movimentacaoRepository, never()).save(any(MovimentacaoEntity.class));
    }

    @Test
    void naoDeveExecutarQuandoContaEstiverInativa() {

        conta.setAtivo(false);

        assertThrows(IllegalStateException.class, () ->
                lancamentoService.executarLancamento(30L)
        );

        verify(movimentacaoRepository, never())
                .save(any(MovimentacaoEntity.class));
    }

    @Test
    void naoDeveExecutarQuandoCategoriaEstiverInativa() {

        categoria.setAtivo(false);

        assertThrows(IllegalStateException.class, () ->
                lancamentoService.executarLancamento(30L)
        );

        verify(movimentacaoRepository, never())
                .save(any(MovimentacaoEntity.class));
    }

    @Test
    void deveSalvarMovimentacaoComDadosCorretos() {

        lancamentoService.executarLancamento(30L);

        ArgumentCaptor<MovimentacaoEntity> captor =
                ArgumentCaptor.forClass(MovimentacaoEntity.class);

        verify(movimentacaoRepository).save(captor.capture());

        MovimentacaoEntity movimentacao = captor.getValue();

        assertEquals(lancamento, movimentacao.getLancamento());
        assertEquals(conta, movimentacao.getConta());
        assertEquals(new BigDecimal("150.00"), movimentacao.getValor());
        assertEquals(TipoCategoria.DESPESA, movimentacao.getTipo());
        assertEquals(LocalDate.now(), movimentacao.getDataExecucao());
    }
}

