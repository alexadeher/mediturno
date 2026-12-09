package com.example.servicio.modules.expediente.repository;

import com.example.servicio.modules.expediente.model.ExpedienteClinico;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;

public interface ExpedienteClinicoRepository extends JpaRepository<ExpedienteClinico, Long> {
    List<ExpedienteClinico> findByPaciente_IdOrderByCreadoEnDesc(Long pacienteId);
    boolean existsByCita_Id(Long citaId);
}