package com.example.servicio.modules.receta.repository;

import com.example.servicio.modules.receta.model.Receta;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;
import java.util.Optional;

public interface RecetaRepository extends JpaRepository<Receta, Long> {
    Optional<Receta> findByHashVerificacion(String hash);
    List<Receta> findByExpediente_Paciente_Id(Long pacienteId);
    List<Receta> findByExpediente_Id(Long expedienteId);
    boolean existsByExpediente_Id(Long expedienteId);
}