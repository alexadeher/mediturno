package com.example.servicio.modules.paciente.dto;

import jakarta.validation.constraints.*;

import java.time.LocalDate;

// email y password son opcionales: solo al crear, dan acceso al portal
public record PacienteRequest(
        @NotBlank @Size(max = 255) String nombreCompleto,
        @Size(max = 20) String telefono,
        @NotBlank @Size(max = 30) String curpOIdentificacion,
        @NotNull @Past LocalDate fechaNacimiento,
        @Size(max = 5) String tipoSangre,
        @Size(max = 500) String alergias,
        @Size(max = 255) String contactoEmergencia,
        @Email String email,
        @Size(min = 8, max = 72) String password) {
}