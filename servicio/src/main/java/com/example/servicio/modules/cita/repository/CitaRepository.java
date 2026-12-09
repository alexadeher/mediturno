package com.example.servicio.modules.cita.repository;

import com.example.servicio.modules.cita.model.Cita;
import com.example.servicio.modules.cita.model.EstadoCita;
import org.springframework.data.jpa.repository.JpaRepository;

import java.time.LocalDateTime;
import java.util.List;

public interface CitaRepository extends JpaRepository<Cita, Long> {
    List<Cita> findByPaciente_IdOrderByProgramadaEnDesc(Long pacienteId);
    List<Cita> findByProgramadaEnBetween(LocalDateTime desde, LocalDateTime hasta);
    List<Cita> findByEstado(EstadoCita estado);
    List<Cita> findByDoctor_IdAndProgramadaEnBetween(Long doctorId, LocalDateTime desde, LocalDateTime hasta);
}