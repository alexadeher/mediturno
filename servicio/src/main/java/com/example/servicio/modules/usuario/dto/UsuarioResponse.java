package com.example.servicio.modules.usuario.dto;

import com.example.servicio.modules.usuario.model.Usuario;

public record UsuarioResponse(Long id, String email, String nombreCompleto, String telefono,
                              String rol, boolean activo) {
    public static UsuarioResponse de(Usuario u) {
        return new UsuarioResponse(u.getId(), u.getEmail(), u.getNombreCompleto(), u.getTelefono(),
                u.getRol().getNombre().name(), u.isActivo());
    }
}