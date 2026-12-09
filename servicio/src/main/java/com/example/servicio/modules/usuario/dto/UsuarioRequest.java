package com.example.servicio.modules.usuario.dto;

import jakarta.validation.constraints.*;

// password: obligatoria al crear, opcional al actualizar
public record UsuarioRequest(
        @NotBlank @Email String email,
        @Size(min = 8, max = 72) String password,
        @NotBlank @Size(max = 255) String nombreCompleto,
        @Size(max = 20) String telefono,
        Boolean activo) {
}