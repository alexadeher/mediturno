package com.example.servicio.modules.catalogo.model;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Entity
@Table(name = "medication_catalog")
@Getter
@Setter
@NoArgsConstructor
public class Medicamento {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(name = "generic_name", nullable = false)
    private String nombreGenerico;

    @Column(name = "commercial_name")
    private String nombreComercial;

    @Column(name = "presentation", nullable = false)
    private String presentacion;

    @Column(name = "default_instructions", length = 500)
    private String indicacionesBase;
}
