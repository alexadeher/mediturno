package com.example.servicio.modules.paciente.controller;

import com.example.servicio.kernel.ApiResponse;
import com.example.servicio.modules.paciente.dto.PacienteRequest;
import com.example.servicio.modules.paciente.dto.PacienteResponse;
import com.example.servicio.modules.paciente.service.PacienteService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/patients")
@PreAuthorize("hasAnyRole('DOCTOR','RECEPTIONIST')")
@RequiredArgsConstructor
public class PacienteController {
    private final PacienteService service;

    @GetMapping
    public ApiResponse<List<PacienteResponse>> listar() {
        return ApiResponse.ok("Pacientes", service.listar());
    }

    @GetMapping("/{id}")
    public ApiResponse<PacienteResponse> obtener(@PathVariable Long id) {
        return ApiResponse.ok("Paciente", service.obtener(id));
    }

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public ApiResponse<PacienteResponse> crear(@Valid @RequestBody PacienteRequest r) {
        return ApiResponse.ok("Paciente registrado", service.crear(r));
    }

    @PutMapping("/{id}")
    public ApiResponse<PacienteResponse> actualizar(@PathVariable Long id, @Valid @RequestBody PacienteRequest r) {
        return ApiResponse.ok("Paciente actualizado", service.actualizar(id, r));
    }
}