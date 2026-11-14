package GusFigue.example.aureum.Categoria;

import GusFigue.example.aureum.Categoria.DTO.AtualizarCategoriaDTO;
import GusFigue.example.aureum.Categoria.DTO.CadastrarCategoriaDTO;
import GusFigue.example.aureum.Categoria.DTO.CategoriaResponseDTO;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/categoria")
@RequiredArgsConstructor
public class CategoriaController {

    private final CategoriaService categoriaService;

    @PostMapping
    public ResponseEntity<CategoriaResponseDTO> criarCategoria(@Valid @RequestBody CadastrarCategoriaDTO dto) {
        CategoriaResponseDTO categoria = categoriaService.cadastrarCategoria(dto);

        return ResponseEntity.status(HttpStatus.CREATED).body(categoria);
    }

    @GetMapping
    public List<CategoriaResponseDTO> listarCategoriasAtivas(CategoriaResponseDTO dto) {
        List<CategoriaResponseDTO> categoria = categoriaService.listarCategoriasAtiva(dto);

        return ResponseEntity.ok(categoria).getBody();
    }

    @GetMapping("/inativas")
    public List<CategoriaResponseDTO> listarCategorias(CategoriaResponseDTO dto) {
        List<CategoriaResponseDTO> categoria = categoriaService.listarCategorias(dto);

        return ResponseEntity.ok(categoria).getBody();
    }

    @GetMapping("/{id}")
    public ResponseEntity<CategoriaResponseDTO> buscarCategoria(@PathVariable Long id) {
        CategoriaResponseDTO categoria = categoriaService.buscarCategoria(id);

        return ResponseEntity.ok().body(categoria);
    }

    @PutMapping("/{id}")
    public ResponseEntity<CategoriaResponseDTO> atualizarCategoria(@Valid @RequestBody AtualizarCategoriaDTO dto, @PathVariable Long id) {
        CategoriaResponseDTO categoriaAtualizada = categoriaService.atualizarCategoria(dto, id);

        return ResponseEntity.ok(categoriaAtualizada);
    }

    @PatchMapping("/inativar/{id}")
    public ResponseEntity<String> inativarCategoria(@PathVariable Long id) {
        CategoriaResponseDTO categoriaInativa = categoriaService.inativarCategoria(id);

        return ResponseEntity.ok("categoria inativada com sucesso");
    }

    @PatchMapping("/ativar/{id}")
    public ResponseEntity<String> ativarCategoria(@PathVariable Long id) {
        CategoriaResponseDTO categoriaAtiva = categoriaService.ativarCategoria(id);

        return ResponseEntity.ok("categoria ativada com sucesso");
    }}
