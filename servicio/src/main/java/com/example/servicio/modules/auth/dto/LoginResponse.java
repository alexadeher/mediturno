package com.example.servicio.modules.auth.dto;

public record LoginResponse(String token, String nombreCompleto, String rol) {
}