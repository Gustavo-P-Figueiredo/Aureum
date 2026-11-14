package GusFigue.example.aureum.Categoria;

import GusFigue.example.aureum.Categoria.DTO.CategoriaResponseDTO;
import org.springframework.stereotype.Component;

@Component
public class CategoriaMapper {

    public CategoriaResponseDTO toDTO(CategoriaEntity categoria) {
        return new CategoriaResponseDTO(
                 categoria.getId(),
                categoria.getNome(),
                categoria.getTipo(),
                categoria.getAtivo()
        );
    }

}
