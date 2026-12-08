package com.example.servicio.modules.cita.controller;

import com.example.servicio.kernel.ApiResponse;
import com.example.servicio.modules.cita.dto.*;
import com.example.servicio.modules.cita.model.EstadoCita;
import com.example.servicio.modules.cita.service.CitaService;
import com.example.servicio.modules.rol.model.NombreRol;
import com.example.servicio.modules.usuario.dto.UsuarioResponse;
import com.example.servicio.modules.usuario.repository.UsuarioRepository;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.format.annotation.DateTimeFormat;
import org.springframework.http.HttpStatus;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDate;
import java.util.List;

@RestController
@RequestMapping("/api/appointments")
@PreAuthorize("hasAnyRole('DOCTOR','RECEPTIONIST')")
@RequiredArgsConstructor
public class CitaController {
    private final CitaService service;
    private final UsuarioRepository usuarios;

    @GetMapping
    public ApiResponse<List<CitaResponse>> listar(
            @RequestParam(required = false) @DateTimeFormat(iso = DateTimeFormat.ISO.DATE) LocalDate fecha,
            @RequestParam(required = false) EstadoCita estado) {
        return ApiResponse.ok("Citas", service.listar(fecha, estado));
    }

    @GetMapping("/doctors")
    public ApiResponse<List<UsuarioResponse>> doctores() {
        return ApiResponse.ok("Doctores",
                usuarios.findByRol_Nombre(NombreRol.DOCTOR).stream().map(UsuarioResponse::de).toList());
    }

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public ApiResponse<CitaResponse> crear(@Valid @RequestBody CitaRequest r) {
        return ApiResponse.ok("Cita creada", service.crear(r));
    }

    @PatchMapping("/{id}/confirm")
    public ApiResponse<CitaResponse> confirmar(@PathVariable Long id) {
        return ApiResponse.ok("Cita confirmada", service.confirmar(id));
    }

    @PatchMapping("/{id}/cancel")
    public ApiResponse<CitaResponse> cancelar(@PathVariable Long id) {
        return ApiResponse.ok("Cita cancelada", service.cancelar(id));
    }

    @PatchMapping("/{id}/reschedule")
    public ApiResponse<CitaResponse> reagendar(@PathVariable Long id, @Valid @RequestBody ReagendarRequest r) {
        return ApiResponse.ok("Cita reagendada", service.reagendar(id, r.programadaEn()));
    }

    @PatchMapping("/{id}/payment")
    public ApiResponse<CitaResponse> pago(@PathVariable Long id, @Valid @RequestBody PagoRequest r) {
        return ApiResponse.ok("Pago actualizado", service.registrarPago(id, r.estadoPago()));
    }
}