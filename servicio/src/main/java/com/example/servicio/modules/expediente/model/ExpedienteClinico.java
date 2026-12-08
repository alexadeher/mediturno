package com.example.servicio.modules.expediente.model;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import com.example.servicio.modules.cita.model.Cita;
import com.example.servicio.modules.paciente.model.Paciente;
import com.example.servicio.modules.usuario.model.Usuario;
import org.hibernate.annotations.CreationTimestamp;
import org.hibernate.annotations.JdbcTypeCode;
import org.hibernate.type.SqlTypes;

import java.time.LocalDateTime;
import java.util.Map;

@Entity
@Table(name = "medical_records")
@Getter
@Setter
@NoArgsConstructor
public class ExpedienteClinico {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @OneToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumn(name = "appointment_id", nullable = false, unique = true)
    private Cita cita;

    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumn(name = "patient_id", nullable = false)
    private Paciente paciente;

    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumn(name = "doctor_id", nullable = false)
    private Usuario doctor;

    @Column(name = "symptoms", columnDefinition = "TEXT")
    private String sintomas;

    @Column(name = "diagnosis", nullable = false, columnDefinition = "TEXT")
    private String diagnostico;

    @JdbcTypeCode(SqlTypes.JSON)
    @Column(name = "vital_signs")
    private Map<String, Object> signosVitales;

    @Column(name = "private_notes", columnDefinition = "TEXT")
    private String notasPrivadas;

    @CreationTimestamp
    @Column(name = "created_at", updatable = false)
    private LocalDateTime creadoEn;

}