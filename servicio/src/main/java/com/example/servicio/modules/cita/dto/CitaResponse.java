package com.example.servicio.modules.cita.dto;

import com.example.servicio.modules.cita.model.Cita;

import java.math.BigDecimal;
import java.time.LocalDateTime;

public record CitaResponse(Long id, Long pacienteId, String paciente, Long doctorId, String doctor,
                           String servicio, LocalDateTime programadaEn, String estado, String estadoPago, BigDecimal tarifa) {
    public static CitaResponse de(Cita c) {
        return new CitaResponse(c.getId(), c.getPaciente().getId(), c.getPaciente().nombreVisible(),
                c.getDoctor().getId(), c.getDoctor().getNombreCompleto(), c.getServicio().getNombre(),
                c.getProgramadaEn(), c.getEstado().name(), c.getEstadoPago().name(), c.getTarifa());
    }
}