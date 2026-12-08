package cita.repository;

import cita.model.Cita;
import cita.model.EstadoCita;
import org.springframework.data.jpa.repository.JpaRepository;

import java.time.LocalDateTime;
import java.util.List;
import java.util.UUID;

public interface CitaRepository extends JpaRepository<Cita, UUID> {
    List<Cita> findByPaciente_IdOrderByProgramadaEnDesc(UUID pacienteId);
    List<Cita> findByProgramadaEnBetween(LocalDateTime desde, LocalDateTime hasta);
    List<Cita> findByEstado(EstadoCita estado);
}