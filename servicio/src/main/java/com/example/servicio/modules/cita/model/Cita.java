package com.example.servicio.modules.cita.model;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import com.example.servicio.modules.catalogo.model.ServicioCatalogo;
import com.example.servicio.modules.paciente.model.Paciente;
import com.example.servicio.modules.usuario.model.Usuario;

import java.math.BigDecimal;
import java.time.LocalDateTime;

@Entity
@Table(name = "appointments")
@Getter
@Setter
@NoArgsConstructor
public class Cita {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumn(name = "patient_id", nullable = false)
    private Paciente paciente;

    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumn(name = "doctor_id", nullable = false)
    private Usuario doctor;

    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumn(name = "service_id", nullable = false)
    private ServicioCatalogo servicio;

    @Column(name = "scheduled_at", nullable = false)
    private LocalDateTime programadaEn;

    @Enumerated(EnumType.STRING)
    @Column(name = "status", nullable = false, length = 20)
    private EstadoCita estado = EstadoCita.PENDING;

    @Enumerated(EnumType.STRING)
    @Column(name = "payment_status", nullable = false, length = 10)
    private EstadoPago estadoPago = EstadoPago.UNPAID;

    @Column(name = "fee", nullable = false, precision = 10, scale = 2)
    private BigDecimal tarifa;

}