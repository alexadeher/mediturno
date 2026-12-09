package com.example.servicio.modules.paciente.repository;

import com.example.servicio.modules.paciente.model.Paciente;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

public interface PacienteRepository extends JpaRepository<Paciente, Long> {
    Optional<Paciente> findByUsuario_Id(Long usuarioId);
    boolean existsByCurpOIdentificacion(String curp);
}