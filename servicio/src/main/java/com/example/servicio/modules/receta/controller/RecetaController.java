package com.example.servicio.modules.receta.controller;

import com.example.servicio.kernel.ApiResponse;
import com.example.servicio.modules.receta.dto.RecetaRequest;
import com.example.servicio.modules.receta.dto.RecetaResponse;
import com.example.servicio.modules.receta.service.RecetaService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequestMapping("/api/prescriptions")
@RequiredArgsConstructor
public class RecetaController {
    private final RecetaService service;

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    @PreAuthorize("hasRole('DOCTOR')")
    public ApiResponse<RecetaResponse> emitir(@Valid @RequestBody RecetaRequest r) {
        return ApiResponse.ok("Receta emitida", service.emitir(r));
    }

    @GetMapping
    @PreAuthorize("hasRole('DOCTOR')")
    public ApiResponse<List<RecetaResponse>> porExpediente(@RequestParam Long expedienteId) {
        return ApiResponse.ok("Recetas", service.porExpediente(expedienteId));
    }

    // Publico: es el destino del codigo QR
    @GetMapping("/verify/{hash}")
    public ApiResponse<RecetaResponse> verificar(@PathVariable String hash) {
        return ApiResponse.ok("Receta auténtica", service.verificar(hash));
    }
}