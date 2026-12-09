package com.example.servicio.modules.receta.dto;

import jakarta.validation.Valid;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotEmpty;
import jakarta.validation.constraints.NotNull;
import java.util.List;

public record RecetaRequest(@NotNull Long expedienteId, @NotEmpty List<@Valid Item> medicamentos,
                            String indicaciones) {
    public record Item(@NotBlank String nombre, @NotBlank String dosis, @NotBlank String frecuencia,
                        @NotBlank String duracion) {
    }
}