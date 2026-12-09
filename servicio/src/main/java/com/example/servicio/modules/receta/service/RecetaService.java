package com.example.servicio.modules.receta.service;

import com.example.servicio.modules.expediente.repository.ExpedienteClinicoRepository;
import com.example.servicio.modules.receta.dto.RecetaRequest;
import com.example.servicio.modules.receta.dto.RecetaResponse;
import com.example.servicio.modules.receta.model.Receta;
import com.example.servicio.modules.receta.repository.RecetaRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.web.server.ResponseStatusException;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import java.security.SecureRandom;
import java.util.HexFormat;
import java.util.List;
import java.util.Map;

@Service
@RequiredArgsConstructor
@Transactional
public class RecetaService {
    private final RecetaRepository recetas;
    private final ExpedienteClinicoRepository expedientes;
    private final SecureRandom random = new SecureRandom();

    public RecetaResponse emitir(RecetaRequest r) {
        Receta receta = new Receta();
        receta.setExpediente(expedientes.findById(r.expedienteId()).orElseThrow(
                () -> new ResponseStatusException(HttpStatus.NOT_FOUND, "Expediente no encontrado")));
        receta.setMedicamentos(r.medicamentos().stream()
                .map(m -> Map.<String, Object>of("nombre", m.nombre(), "dosis", m.dosis(),
                        "frecuencia", m.frecuencia(), "duracion", m.duracion()))
                .toList());
        receta.setIndicaciones(r.indicaciones());
        byte[] bytes = new byte[32];
        random.nextBytes(bytes);
        receta.setHashVerificacion(HexFormat.of().formatHex(bytes));
        return RecetaResponse.de(recetas.save(receta));
    }

    public List<RecetaResponse> porExpediente(Long expedienteId) {
        return recetas.findByExpediente_Id(expedienteId).stream().map(RecetaResponse::de).toList();
    }

    public List<RecetaResponse> porPaciente(Long pacienteId) {
        return recetas.findByExpediente_Paciente_Id(pacienteId).stream().map(RecetaResponse::de).toList();
    }

    public RecetaResponse verificar(String hash) {
        return recetas.findByHashVerificacion(hash).map(RecetaResponse::de).orElseThrow(
                () -> new ResponseStatusException(HttpStatus.NOT_FOUND, "Receta no válida"));
    }
}