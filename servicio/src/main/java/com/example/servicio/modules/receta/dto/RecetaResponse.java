package com.example.servicio.modules.receta.dto;

import com.example.servicio.modules.receta.model.Receta;
import java.time.LocalDateTime;
import java.util.List;
import java.util.Map;

// Sin diagnostico ni notas: tambien la ven el paciente y la verificacion publica
public record RecetaResponse(Long id, String hashVerificacion, String paciente, String doctor,
                             List<Map<String, Object>> medicamentos, String indicaciones, LocalDateTime emitidaEn) {
    public static RecetaResponse de(Receta r) {
        return new RecetaResponse(r.getId(), r.getHashVerificacion(),
                r.getExpediente().getPaciente().nombreVisible(),
                r.getExpediente().getDoctor().getNombreCompleto(),
                r.getMedicamentos(), r.getIndicaciones(), r.getEmitidaEn());
    }
}