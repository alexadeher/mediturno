package com.example.servicio.modules.portal.controller;

import com.example.servicio.kernel.ApiResponse;
import com.example.servicio.modules.cita.dto.CitaResponse;
import com.example.servicio.modules.cita.repository.CitaRepository;
import com.example.servicio.modules.paciente.repository.PacienteRepository;
import com.example.servicio.modules.receta.dto.RecetaResponse;
import com.example.servicio.modules.receta.service.RecetaService;
import com.example.servicio.modules.usuario.repository.UsuarioRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.web.server.ResponseStatusException;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import java.security.Principal;
import java.util.List;

// El paciente sale del token, nunca de un parametro: solo ve lo suyo
@RestController
@RequestMapping("/api/me")
@PreAuthorize("hasRole('PATIENT')")
@RequiredArgsConstructor
public class MiSaludController {
    private final UsuarioRepository usuarios;
    private final PacienteRepository pacientes;
    private final CitaRepository citas;
    private final RecetaService recetas;

    @GetMapping("/appointments")
    @Transactional(readOnly = true)
    public ApiResponse<List<CitaResponse>> misCitas(Principal principal) {
        return ApiResponse.ok("Mis citas", citas
                .findByPaciente_IdOrderByProgramadaEnDesc(pacienteId(principal))
                .stream().map(CitaResponse::de).toList());
    }

    @GetMapping("/prescriptions")
    public ApiResponse<List<RecetaResponse>> misRecetas(Principal principal) {
        return ApiResponse.ok("Mis recetas", recetas.porPaciente(pacienteId(principal)));
    }

    private Long pacienteId(Principal principal) {
        return usuarios.findByEmail(principal.getName())
                .flatMap(u -> pacientes.findByUsuario_Id(u.getId()))
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "Paciente no encontrado"))
                .getId();
    }
}