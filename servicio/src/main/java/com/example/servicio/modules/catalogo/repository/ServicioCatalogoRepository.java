package com.example.servicio.modules.catalogo.repository;

import com.example.servicio.modules.catalogo.model.ServicioCatalogo;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;

public interface ServicioCatalogoRepository extends JpaRepository<ServicioCatalogo, Long> {
    List<ServicioCatalogo> findByActivoTrue();
}