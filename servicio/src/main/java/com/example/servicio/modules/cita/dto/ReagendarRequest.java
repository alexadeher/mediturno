package com.example.servicio.modules.cita.dto;

import jakarta.validation.constraints.Future;
import jakarta.validation.constraints.NotNull;

import java.time.LocalDateTime;

public record ReagendarRequest(@NotNull @Future LocalDateTime programadaEn) {
}