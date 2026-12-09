package com.example.servicio.modules.catalogo.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;

public record MedicamentoRequest(
        @NotBlank @Size(max = 255) String nombreGenerico,
        @Size(max = 255) String nombreComercial,
        @NotBlank @Size(max = 255) String presentacion,
        @Size(max = 500) String indicacionesBase) {
}