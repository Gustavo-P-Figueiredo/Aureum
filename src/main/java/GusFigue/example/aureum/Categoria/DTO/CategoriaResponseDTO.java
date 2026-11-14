package GusFigue.example.aureum.Categoria.DTO;

import GusFigue.example.aureum.Categoria.tipoCategoria;

public record CategoriaResponseDTO(
        Long id,

        String nome,

        tipoCategoria tipo,

        Boolean ativo
) {}
