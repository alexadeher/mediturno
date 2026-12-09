package com.example.servicio.modules.catalogo.dto;

import jakarta.validation.constraints.*;

import java.math.BigDecimal;

public record ServicioRequest(
        @NotBlank @Size(max = 255) String nombre,
        @Size(max = 500) String descripcion,
        @NotNull @PositiveOrZero @Digits(integer = 8, fraction = 2) BigDecimal tarifaBase,
        @NotNull @Positive Integer duracionMinutos) {
}