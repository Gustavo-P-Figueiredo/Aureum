package GusFigue.example.aureum.Categoria;

import GusFigue.example.aureum.Categoria.DTO.AtualizarCategoriaDTO;
import GusFigue.example.aureum.Categoria.DTO.CadastrarCategoriaDTO;
import GusFigue.example.aureum.Categoria.DTO.CategoriaResponseDTO;
import GusFigue.example.aureum.Usuario.UsuarioEntity;
import GusFigue.example.aureum.Utils.ExceptionHandler.CategoriaNaoEncontradaException;
import GusFigue.example.aureum.Utils.UsuarioAutenticado;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class CategoriaService {

    private final CategoriaRepository categoriaRepository;

    private final UsuarioAutenticado usuarioAutenticado;

    private final CategoriaMapper categoriaMapper;

    public CategoriaResponseDTO cadastrarCategoria(CadastrarCategoriaDTO dto) {
        CategoriaEntity categoriaEntity = new CategoriaEntity();

                categoriaEntity.setNome(dto.nome());
                categoriaEntity.setDescricao(dto.descricao());
                categoriaEntity.setTipo(dto.tipo());
                categoriaEntity.setAtivo(true);
                categoriaEntity.setProprietario(usuarioAutenticado.buscarUsuarioAutenticado());

                CategoriaEntity categoriaSalva = categoriaRepository.save(categoriaEntity);

                return categoriaMapper.toDTO(categoriaSalva);
    }

    public List<CategoriaResponseDTO> listarCategorias(CategoriaResponseDTO dto) {
        UsuarioEntity usuarioEntity = usuarioAutenticado.buscarUsuarioAutenticado();

        List<CategoriaEntity> categorias = categoriaRepository.findAllByProprietario_Id(usuarioEntity.getId());

        return categorias.stream()
                .map(categoriaMapper::toDTO)
                .toList();
    }

    public List<CategoriaResponseDTO> listarCategoriasAtiva(CategoriaResponseDTO dto) {
        UsuarioEntity usuarioEntity = usuarioAutenticado.buscarUsuarioAutenticado();

        List<CategoriaEntity> categoriasAtivas = categoriaRepository.findAllByProprietario_IdAndAtivoTrue(usuarioEntity.getId());

        return categoriasAtivas.stream()
                .map(categoriaMapper::toDTO)
                .toList();
    }

    public CategoriaResponseDTO buscarCategoria(Long id) {
        UsuarioEntity usuarioEntity = usuarioAutenticado.buscarUsuarioAutenticado();

        CategoriaEntity categoriaEntity = categoriaRepository.findByIdAndProprietario_Id(id, usuarioEntity.getId())
                .orElseThrow(() -> new CategoriaNaoEncontradaException("Categoria não encontrada"));

        return categoriaMapper.toDTO(categoriaEntity);
    }

    public CategoriaResponseDTO atualizarCategoria(AtualizarCategoriaDTO dto, Long id) {
        UsuarioEntity usuarioEntity = usuarioAutenticado.buscarUsuarioAutenticado();

        CategoriaEntity categoriaEntity = categoriaRepository.findByIdAndProprietario_Id(id, usuarioEntity.getId())
                .orElseThrow(() -> new CategoriaNaoEncontradaException("Categoria não encontrada"));

        categoriaEntity.setNome(dto.nome());
        categoriaEntity.setDescricao(dto.descricao());
        categoriaEntity.setTipo(dto.tipo());

        CategoriaEntity categoriaAtualizada = categoriaRepository.save(categoriaEntity);

        return categoriaMapper.toDTO(categoriaAtualizada);
    }

    public CategoriaResponseDTO inativarCategoria(Long id) {
        UsuarioEntity usuarioEntity = usuarioAutenticado.buscarUsuarioAutenticado();

        CategoriaEntity categoriaEntity = categoriaRepository.findByIdAndProprietario_Id(id, usuarioEntity.getId())
                .orElseThrow(() -> new CategoriaNaoEncontradaException("Categoria não encontrada"));

        categoriaEntity.setAtivo(false);

        CategoriaEntity categoriaInativada = categoriaRepository.save(categoriaEntity);

        return categoriaMapper.toDTO(categoriaInativada);
    }

    public CategoriaResponseDTO ativarCategoria(Long id) {
        UsuarioEntity usuarioEntity = usuarioAutenticado.buscarUsuarioAutenticado();

        CategoriaEntity categoriaEntity = categoriaRepository.findByIdAndProprietario_Id(id, usuarioEntity.getId())
                .orElseThrow(() -> new CategoriaNaoEncontradaException("Categoria não encontrada"));

        categoriaEntity.setAtivo(true);

        CategoriaEntity categoriaAtiva = categoriaRepository.save(categoriaEntity);

        return categoriaMapper.toDTO(categoriaAtiva);
    }
}
