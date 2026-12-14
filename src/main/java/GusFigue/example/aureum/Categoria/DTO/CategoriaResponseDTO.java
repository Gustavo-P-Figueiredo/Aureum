package GusFigue.example.aureum.Categoria.DTO;

import GusFigue.example.aureum.Categoria.TipoCategoria;

public record CategoriaResponseDTO(
        Long id,

        String nome,

        TipoCategoria tipo,

        Boolean ativo
) {}
