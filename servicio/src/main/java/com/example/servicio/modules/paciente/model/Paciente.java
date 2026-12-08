package com.example.servicio.modules.paciente.model;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import com.example.servicio.modules.usuario.model.Usuario;

import java.time.LocalDate;

@Entity
@Table(name = "patients")
@Getter
@Setter
@NoArgsConstructor
public class Paciente {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @OneToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "user_id", unique = true)
    private Usuario usuario;

    @Column(name = "curp_or_id", nullable = false, unique = true, length = 30)
    private String curpOIdentificacion;

    @Column(name = "birth_date", nullable = false)
    private LocalDate fechaNacimiento;

    @Column(name = "blood_type", length = 5)
    private String tipoSangre;

    @Column(name = "allergies", length = 500)
    private String alergias;

    @Column(name = "emergency_contact")
    private String contactoEmergencia;

}