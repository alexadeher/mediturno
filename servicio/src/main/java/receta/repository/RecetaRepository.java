package receta.repository;

import receta.model.Receta;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;
import java.util.Optional;
import java.util.UUID;

public interface RecetaRepository extends JpaRepository<Receta, UUID> {
    Optional<Receta> findByHashVerificacion(String hash);
    List<Receta> findByExpediente_Paciente_Id(UUID pacienteId);
}