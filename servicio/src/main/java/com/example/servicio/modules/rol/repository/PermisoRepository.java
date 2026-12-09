package com.example.servicio.modules.rol.repository;

import com.example.servicio.modules.rol.model.Permiso;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.Optional;

public interface PermisoRepository extends JpaRepository<Permiso, Long> {
    Optional<Permiso> findBySlug(String slug);
}
