package com.example.servicio.modules.usuario.controller;

import com.example.servicio.kernel.ApiResponse;
import com.example.servicio.modules.usuario.dto.UsuarioRequest;
import com.example.servicio.modules.usuario.dto.UsuarioResponse;
import com.example.servicio.modules.usuario.service.RecepcionistaService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/users/receptionists")
@PreAuthorize("hasRole('DOCTOR')")
@RequiredArgsConstructor
public class RecepcionistaController {
    private final RecepcionistaService service;

    @GetMapping
    public ApiResponse<List<UsuarioResponse>> listar() {
        return ApiResponse.ok("Recepcionistas", service.listar());
    }

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public ApiResponse<UsuarioResponse> crear(@Valid @RequestBody UsuarioRequest r) {
        return ApiResponse.ok("Recepcionista creado", service.crear(r));
    }

    @PutMapping("/{id}")
    public ApiResponse<UsuarioResponse> actualizar(@PathVariable Long id, @Valid @RequestBody UsuarioRequest r) {
        return ApiResponse.ok("Recepcionista actualizado", service.actualizar(id, r));
    }

    @DeleteMapping("/{id}")
    public ApiResponse<Void> desactivar(@PathVariable Long id) {
        service.desactivar(id);
        return ApiResponse.ok("Recepcionista desactivado", null);
    }
}