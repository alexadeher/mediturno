package com.example.servicio.modules.paciente.model;

import com.example.servicio.modules.usuario.model.Usuario;
import jakarta.persistence.*;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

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

    @Column(name = "full_name")
    private String nombreCompleto;

    @Column(name = "phone", length = 20)
    private String telefono;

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

    // Pacientes creados antes (usuario demo) toman el nombre de su cuenta
    public String nombreVisible() {
        return nombreCompleto != null || usuario == null ? nombreCompleto : usuario.getNombreCompleto();
    }
}