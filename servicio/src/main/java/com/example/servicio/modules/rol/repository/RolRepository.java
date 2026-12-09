package com.example.servicio.modules.rol.repository;

import com.example.servicio.modules.rol.model.NombreRol;
import com.example.servicio.modules.rol.model.Rol;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

public interface RolRepository extends JpaRepository<Rol, Long> {
    Optional<Rol> findByNombre(NombreRol nombre);
}