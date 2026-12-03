package GusFigue.example.aureum.Lancamento;

import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;
import java.util.Optional;

public interface LancamentoRepository extends JpaRepository<LancamentoEntity, Long>{

    List<LancamentoEntity> findAllByProprietario_id(Long usuario_id);

    List<LancamentoEntity> findAllByProprietario_idAndAtivoTrue(Long usuario_id);

    Optional<LancamentoEntity> findByIdAndProprietario_id(Long id, Long usuario_id);
}
