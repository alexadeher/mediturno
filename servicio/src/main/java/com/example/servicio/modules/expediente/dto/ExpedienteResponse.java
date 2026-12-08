package com.example.servicio.modules.expediente.dto;

import com.example.servicio.modules.expediente.model.ExpedienteClinico;
import java.time.LocalDateTime;
import java.util.Map;

public record ExpedienteResponse(Long id, Long citaId, Long pacienteId, String paciente, String sintomas,
                                 String diagnostico, Map<String, Object> signosVitales, String notasPrivadas, LocalDateTime creadoEn) {
    public static ExpedienteResponse de(ExpedienteClinico e) {
        return new ExpedienteResponse(e.getId(), e.getCita().getId(), e.getPaciente().getId(),
                e.getPaciente().nombreVisible(), e.getSintomas(), e.getDiagnostico(),
                e.getSignosVitales(), e.getNotasPrivadas(), e.getCreadoEn());
    }
}