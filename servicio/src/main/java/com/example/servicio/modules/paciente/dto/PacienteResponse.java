package com.example.servicio.modules.paciente.dto;

import com.example.servicio.modules.paciente.model.Paciente;

import java.time.LocalDate;

public record PacienteResponse(Long id, String nombreCompleto, String telefono, String curpOIdentificacion,
                               LocalDate fechaNacimiento, String tipoSangre, String alergias, String contactoEmergencia) {
    public static PacienteResponse de(Paciente p) {
        return new PacienteResponse(p.getId(), p.nombreVisible(), p.getTelefono(), p.getCurpOIdentificacion(),
                p.getFechaNacimiento(), p.getTipoSangre(), p.getAlergias(), p.getContactoEmergencia());
    }
}