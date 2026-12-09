package com.example.servicio.modules.expediente.service;

import com.example.servicio.modules.cita.model.Cita;
import com.example.servicio.modules.cita.model.EstadoCita;
import com.example.servicio.modules.cita.repository.CitaRepository;
import com.example.servicio.modules.expediente.dto.ExpedienteRequest;
import com.example.servicio.modules.expediente.dto.ExpedienteResponse;
import com.example.servicio.modules.expediente.model.ExpedienteClinico;
import com.example.servicio.modules.expediente.repository.ExpedienteClinicoRepository;
import com.example.servicio.modules.receta.repository.RecetaRepository;
import com.example.servicio.modules.usuario.repository.UsuarioRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.web.server.ResponseStatusException;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import java.util.List;

@Service
@RequiredArgsConstructor
@Transactional
public class ExpedienteService {
    private final ExpedienteClinicoRepository expedientes;
    private final CitaRepository citas;
    private final UsuarioRepository usuarios;
    private final RecetaRepository recetas;

    public List<ExpedienteResponse> porPaciente(Long pacienteId) {
        return expedientes.findByPaciente_IdOrderByCreadoEnDesc(pacienteId).stream()
                .map(ExpedienteResponse::de).toList();
    }

    public ExpedienteResponse obtener(Long id) {
        return ExpedienteResponse.de(buscar(id));
    }

    public ExpedienteResponse crear(ExpedienteRequest r, String emailDoctor) {
        Cita cita = citas.findById(r.citaId())
                .orElseThrow(() -> error(HttpStatus.NOT_FOUND, "Cita no encontrada"));
        if (cita.getEstado() == EstadoCita.CANCELLED) throw error(HttpStatus.CONFLICT, "La cita está cancelada");
        if (expedientes.existsByCita_Id(cita.getId())) {
            throw error(HttpStatus.CONFLICT, "La cita ya tiene expediente");
        }
        ExpedienteClinico e = new ExpedienteClinico();
        e.setCita(cita);
        e.setPaciente(cita.getPaciente());
        e.setDoctor(usuarios.findByEmail(emailDoctor).orElseThrow());
        cita.setEstado(EstadoCita.COMPLETED);
        return guardar(e, r);
    }

    public ExpedienteResponse actualizar(Long id, ExpedienteRequest r) {
        return guardar(buscar(id), r);
    }

    public void eliminar(Long id) {
        ExpedienteClinico e = buscar(id);
        if (recetas.existsByExpediente_Id(id)) {
            throw error(HttpStatus.CONFLICT, "El expediente tiene recetas emitidas");
        }
        e.getCita().setEstado(EstadoCita.CONFIRMED);
        expedientes.delete(e);
    }

    private ExpedienteResponse guardar(ExpedienteClinico e, ExpedienteRequest r) {
        e.setSintomas(r.sintomas());
        e.setDiagnostico(r.diagnostico());
        e.setSignosVitales(r.signosVitales());
        e.setNotasPrivadas(r.notasPrivadas());
        return ExpedienteResponse.de(expedientes.save(e));
    }

    private ExpedienteClinico buscar(Long id) {
        return expedientes.findById(id)
                .orElseThrow(() -> error(HttpStatus.NOT_FOUND, "Expediente no encontrado"));
    }

    private ResponseStatusException error(HttpStatus estado, String mensaje) {
        return new ResponseStatusException(estado, mensaje);
    }
}