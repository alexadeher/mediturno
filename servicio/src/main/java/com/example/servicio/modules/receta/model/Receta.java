package com.example.servicio.modules.receta.model;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import com.example.servicio.modules.expediente.model.ExpedienteClinico;
import org.hibernate.annotations.CreationTimestamp;
import org.hibernate.annotations.JdbcTypeCode;
import org.hibernate.type.SqlTypes;

import java.time.LocalDateTime;
import java.util.List;
import java.util.Map;

@Entity
@Table(name = "prescriptions")
@Getter
@Setter
@NoArgsConstructor
public class Receta {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumn(name = "medical_record_id", nullable = false)
    private ExpedienteClinico expediente;

    @Column(name = "verification_hash", nullable = false, unique = true, length = 64)
    private String hashVerificacion;

    @JdbcTypeCode(SqlTypes.JSON)
    @Column(name = "medications", nullable = false)
    private List<Map<String, Object>> medicamentos;

    @Column(name = "instructions", columnDefinition = "TEXT")
    private String indicaciones;

    @CreationTimestamp
    @Column(name = "issued_at", updatable = false)
    private LocalDateTime emitidaEn;

}