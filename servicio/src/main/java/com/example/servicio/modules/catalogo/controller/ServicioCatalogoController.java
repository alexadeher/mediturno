package com.example.servicio.modules.catalogo.controller;

import com.example.servicio.kernel.ApiResponse;
import com.example.servicio.modules.catalogo.dto.ServicioRequest;
import com.example.servicio.modules.catalogo.model.ServicioCatalogo;
import com.example.servicio.modules.catalogo.service.ServicioCatalogoService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/catalog/services")
@PreAuthorize("hasRole('DOCTOR')")
@RequiredArgsConstructor
public class ServicioCatalogoController {
    private final ServicioCatalogoService service;

    @PreAuthorize("hasAnyRole('DOCTOR','RECEPTIONIST')")
    @GetMapping
    public ApiResponse<List<ServicioCatalogo>> listar() {
        return ApiResponse.ok("Servicios", service.listar());
    }

    @PreAuthorize("hasAnyRole('DOCTOR','RECEPTIONIST')")
    @GetMapping("/{id}")
    public ApiResponse<ServicioCatalogo> obtener(@PathVariable Long id) {
        return ApiResponse.ok("Servicios", service.obtener(id));
    }

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public ApiResponse<ServicioCatalogo> crear(@Valid @RequestBody ServicioRequest r) {
        return ApiResponse.ok("Registro creado", service.crear(r));
    }

    @PutMapping("/{id}")
    public ApiResponse<ServicioCatalogo> actualizar(@PathVariable Long id, @Valid @RequestBody ServicioRequest r) {
        return ApiResponse.ok("Registro actualizado", service.actualizar(id, r));
    }

    @DeleteMapping("/{id}")
    public ApiResponse<Void> eliminar(@PathVariable Long id) {
        service.desactivar(id);
        return ApiResponse.ok("Registro dado de baja", null);
    }
}