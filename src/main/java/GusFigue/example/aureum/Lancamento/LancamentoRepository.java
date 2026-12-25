package GusFigue.example.aureum.Lancamento;

import org.springframework.data.jpa.repository.EntityGraph;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;
import java.util.Optional;

public interface LancamentoRepository extends JpaRepository<LancamentoEntity, Long> {

    List<LancamentoEntity> findAllByProprietario_Id(Long usuarioId);

    List<LancamentoEntity> findAllByProprietario_IdAndAtivoTrue(Long usuarioId);

    Optional<LancamentoEntity> findByIdAndProprietario_Id(Long id, Long usuarioId);

    @EntityGraph(attributePaths = {"conta", "categoria", "proprietario"})
    List<LancamentoEntity> findAllByAtivoTrue();
}