package GusFigue.example.aureum.Categoria.DTO;

import GusFigue.example.aureum.Categoria.tipoCategoria;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;

public record AtualizarCategoriaDTO(
        @NotBlank
        @Size(max = 255)
        String nome,

        @NotBlank
        @Size(max = 300)
        String descricao,

        @NotNull
        tipoCategoria tipo,

        Boolean ativo
) {}
