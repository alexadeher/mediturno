package com.example.servicio.modules.catalogo.controller;

import com.example.servicio.kernel.ApiResponse;
import com.example.servicio.modules.catalogo.dto.MedicamentoRequest;
import com.example.servicio.modules.catalogo.model.Medicamento;
import com.example.servicio.modules.catalogo.service.MedicamentoService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/catalog/medications")
@PreAuthorize("hasRole('DOCTOR')")
@RequiredArgsConstructor
public class MedicamentoController {
    private final MedicamentoService service;

    @GetMapping
    public ApiResponse<List<Medicamento>> listar(@RequestParam(required = false) String nombre) {
        return ApiResponse.ok("Medicamentos", service.listar(nombre));
    }

    @GetMapping("/{id}")
    public ApiResponse<Medicamento> obtener(@PathVariable Long id) {
        return ApiResponse.ok("Medicamentos", service.obtener(id));
    }

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public ApiResponse<Medicamento> crear(@Valid @RequestBody MedicamentoRequest r) {
        return ApiResponse.ok("Registro creado", service.crear(r));
    }

    @PutMapping("/{id}")
    public ApiResponse<Medicamento> actualizar(@PathVariable Long id, @Valid @RequestBody MedicamentoRequest r) {
        return ApiResponse.ok("Registro actualizado", service.actualizar(id, r));
    }

    @DeleteMapping("/{id}")
    public ApiResponse<Void> eliminar(@PathVariable Long id) {
        service.eliminar(id);
        return ApiResponse.ok("Registro dado de baja", null);
    }
}