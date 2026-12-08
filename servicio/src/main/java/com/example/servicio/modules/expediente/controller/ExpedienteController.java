package com.example.servicio.modules.expediente.controller;

import com.example.servicio.kernel.ApiResponse;
import com.example.servicio.modules.expediente.dto.ExpedienteRequest;
import com.example.servicio.modules.expediente.dto.ExpedienteResponse;
import com.example.servicio.modules.expediente.service.ExpedienteService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;
import java.security.Principal;
import java.util.List;

@RestController
@RequestMapping("/api/medical-records")
@PreAuthorize("hasRole('DOCTOR')")
@RequiredArgsConstructor
public class ExpedienteController {
    private final ExpedienteService service;

    @GetMapping
    public ApiResponse<List<ExpedienteResponse>> porPaciente(@RequestParam Long pacienteId) {
        return ApiResponse.ok("Expedientes", service.porPaciente(pacienteId));
    }

    @GetMapping("/{id}")
    public ApiResponse<ExpedienteResponse> obtener(@PathVariable Long id) {
        return ApiResponse.ok("Expediente", service.obtener(id));
    }

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public ApiResponse<ExpedienteResponse> crear(@Valid @RequestBody ExpedienteRequest r, Principal principal) {
        return ApiResponse.ok("Expediente creado", service.crear(r, principal.getName()));
    }

    @PutMapping("/{id}")
    public ApiResponse<ExpedienteResponse> actualizar(@PathVariable Long id,
                                                      @Valid @RequestBody ExpedienteRequest r) {
        return ApiResponse.ok("Expediente actualizado", service.actualizar(id, r));
    }

    @DeleteMapping("/{id}")
    public ApiResponse<Void> eliminar(@PathVariable Long id) {
        service.eliminar(id);
        return ApiResponse.ok("Expediente eliminado", null);
    }
}