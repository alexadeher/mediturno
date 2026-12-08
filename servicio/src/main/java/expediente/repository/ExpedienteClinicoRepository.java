package expediente.repository;

import expediente.model.ExpedienteClinico;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;
import java.util.UUID;

public interface ExpedienteClinicoRepository extends JpaRepository<ExpedienteClinico, UUID> {
    List<ExpedienteClinico> findByPaciente_IdOrderByCreadoEnDesc(UUID pacienteId);
}