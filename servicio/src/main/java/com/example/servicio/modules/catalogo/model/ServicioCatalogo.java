package com.example.servicio.modules.catalogo.model;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import java.math.BigDecimal;

@Entity
@Table(name = "service_catalog")
@Getter
@Setter
@NoArgsConstructor
public class ServicioCatalogo {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(name = "name", nullable = false)
    private String nombre;

    @Column(name = "description", length = 500)
    private String descripcion;

    @Column(name = "default_fee", nullable = false, precision = 10, scale = 2)
    private BigDecimal tarifaBase;

    @Column(name = "duration_minutes", nullable = false)
    private Integer duracionMinutos;

    @Column(name = "is_active", nullable = false)
    private boolean activo = true;
}