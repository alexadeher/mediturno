package com.example.servicio.modules.cita.service;

import com.example.servicio.modules.catalogo.model.ServicioCatalogo;
import com.example.servicio.modules.catalogo.repository.ServicioCatalogoRepository;
import com.example.servicio.modules.cita.dto.CitaRequest;
import com.example.servicio.modules.cita.dto.CitaResponse;
import com.example.servicio.modules.cita.model.Cita;
import com.example.servicio.modules.cita.model.EstadoCita;
import com.example.servicio.modules.cita.model.EstadoPago;
import com.example.servicio.modules.cita.repository.CitaRepository;
import com.example.servicio.modules.paciente.repository.PacienteRepository;
import com.example.servicio.modules.rol.model.NombreRol;
import com.example.servicio.modules.usuario.model.Usuario;
import com.example.servicio.modules.usuario.repository.UsuarioRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.server.ResponseStatusException;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.Comparator;
import java.util.List;

@Service
@RequiredArgsConstructor
@Transactional
public class CitaService {
    private final CitaRepository citas;
    private final PacienteRepository pacientes;
    private final UsuarioRepository usuarios;
    private final ServicioCatalogoRepository servicios;

    public List<CitaResponse> listar(LocalDate fecha, EstadoCita estado) {
        List<Cita> base = fecha == null ? citas.findAll()
                : citas.findByProgramadaEnBetween(fecha.atStartOfDay(), fecha.atTime(23, 59, 59));
        return base.stream()
                .filter(c -> estado == null || c.getEstado() == estado)
                .sorted(Comparator.comparing(Cita::getProgramadaEn))
                .map(CitaResponse::de).toList();
    }

    public CitaResponse crear(CitaRequest r) {
        Cita c = new Cita();
        c.setPaciente(pacientes.findById(r.pacienteId())
                .orElseThrow(() -> error(HttpStatus.NOT_FOUND, "Paciente no encontrado")));
        c.setDoctor(usuarios.findById(r.doctorId())
                .filter(u -> u.isActivo() && u.getRol().getNombre() == NombreRol.DOCTOR)
                .orElseThrow(() -> error(HttpStatus.NOT_FOUND, "Doctor no encontrado")));
        ServicioCatalogo s = servicios.findById(r.servicioId()).filter(ServicioCatalogo::isActivo)
                .orElseThrow(() -> error(HttpStatus.NOT_FOUND, "Servicio no disponible"));
        c.setServicio(s);
        c.setTarifa(r.tarifa() != null ? r.tarifa() : s.getTarifaBase());
        validarHorario(c, r.programadaEn());
        c.setProgramadaEn(r.programadaEn());
        return CitaResponse.de(citas.save(c));
    }

    public CitaResponse confirmar(Long id) {
        Cita c = abierta(id);
        c.setEstado(EstadoCita.CONFIRMED);
        return CitaResponse.de(c);
    }

    public CitaResponse cancelar(Long id) {
        Cita c = abierta(id);
        c.setEstado(EstadoCita.CANCELLED);
        return CitaResponse.de(c);
    }

    public CitaResponse reagendar(Long id, LocalDateTime nueva) {
        Cita c = abierta(id);
        validarHorario(c, nueva);
        c.setProgramadaEn(nueva);
        c.setEstado(EstadoCita.PENDING);
        return CitaResponse.de(c);
    }

    public CitaResponse registrarPago(Long id, EstadoPago estadoPago) {
        Cita c = buscar(id);
        if (c.getEstado() == EstadoCita.CANCELLED) {
            throw error(HttpStatus.CONFLICT, "La cita está cancelada");
        }
        c.setEstadoPago(estadoPago);
        return CitaResponse.de(c);
    }

    // Dos citas del mismo doctor no pueden traslaparse
    private void validarHorario(Cita nueva, LocalDateTime inicio) {
        LocalDateTime fin = inicio.plusMinutes(nueva.getServicio().getDuracionMinutos());
        boolean ocupado = citas
                .findByDoctor_IdAndProgramadaEnBetween(nueva.getDoctor().getId(), inicio.minusDays(1), fin)
                .stream()
                .filter(c -> c.getEstado() != EstadoCita.CANCELLED && !c.getId().equals(nueva.getId()))
                .anyMatch(c -> c.getProgramadaEn().isBefore(fin)
                        && c.getProgramadaEn().plusMinutes(c.getServicio().getDuracionMinutos()).isAfter(inicio));
        if (ocupado) throw error(HttpStatus.CONFLICT, "El doctor ya tiene una cita en ese horario");
    }

    private Cita buscar(Long id) {
        return citas.findById(id).orElseThrow(() -> error(HttpStatus.NOT_FOUND, "Cita no encontrada"));
    }

    private Cita abierta(Long id) {
        Cita c = buscar(id);
        if (c.getEstado() == EstadoCita.CANCELLED || c.getEstado() == EstadoCita.COMPLETED) {
            throw error(HttpStatus.CONFLICT, "La cita ya está cerrada");
        }
        return c;
    }

    private ResponseStatusException error(HttpStatus estado, String mensaje) {
        return new ResponseStatusException(estado, mensaje);
    }
}