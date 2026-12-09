package com.example.servicio.modules.cita.dto;

import jakarta.validation.constraints.*;

import java.math.BigDecimal;
import java.time.LocalDateTime;

public record CitaRequest(
        @NotNull Long pacienteId,
        @NotNull Long doctorId,
        @NotNull Long servicioId,
        @NotNull @Future LocalDateTime programadaEn,
        @PositiveOrZero @Digits(integer = 8, fraction = 2) BigDecimal tarifa) {
}