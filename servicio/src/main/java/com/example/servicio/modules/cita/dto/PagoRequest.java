package com.example.servicio.modules.cita.dto;

import com.example.servicio.modules.cita.model.EstadoPago;
import jakarta.validation.constraints.NotNull;

public record PagoRequest(@NotNull EstadoPago estadoPago) {
}