package GusFigue.example.aureum.Categoria;

import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;
import java.util.Optional;

public interface CategoriaRepository extends JpaRepository<CategoriaEntity, Long> {

    List<CategoriaEntity> findAllByProprietario_Id (Long usuarioId);

    List<CategoriaEntity> findAllByProprietario_IdAndAtivoTrue (Long usuarioId);

    Optional<CategoriaEntity> findByIdAndProprietario_Id (Long id, Long usuarioId);

}
