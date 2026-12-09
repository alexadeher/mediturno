package com.example.servicio.modules.expediente.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import java.util.Map;

public record ExpedienteRequest(@NotNull Long citaId, String sintomas, @NotBlank String diagnostico,
                                Map<String, Object> signosVitales, String notasPrivadas) {
}