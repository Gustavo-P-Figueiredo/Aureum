package GusFigue.example.aureum.Conta;

import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;
import java.util.Optional;

public interface ContaRepository extends JpaRepository<ContaEntity, Long> {

    List<ContaEntity> findAllByProprietario_Id (Long usuarioId);

    List<ContaEntity> findAllByProprietario_IdAndAtivoTrue (Long usuarioId);

    Optional<ContaEntity> findByIdAndProprietario_Id (Long id, Long usuarioId);
}
