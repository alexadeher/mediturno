package com.example.servicio.modules.catalogo.service;

import com.example.servicio.modules.catalogo.dto.ServicioRequest;
import com.example.servicio.modules.catalogo.model.ServicioCatalogo;
import com.example.servicio.modules.catalogo.repository.ServicioCatalogoRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.server.ResponseStatusException;

import java.util.List;

@Service
@RequiredArgsConstructor
@Transactional
public class ServicioCatalogoService {
    private final ServicioCatalogoRepository repo;

    public List<ServicioCatalogo> listar() {
        return repo.findAll();
    }

    public ServicioCatalogo obtener(Long id) {
        return repo.findById(id).orElseThrow(
                () -> new ResponseStatusException(HttpStatus.NOT_FOUND, "Servicio no encontrado"));
    }

    public ServicioCatalogo crear(ServicioRequest r) {
        return guardar(new ServicioCatalogo(), r);
    }

    public ServicioCatalogo actualizar(Long id, ServicioRequest r) {
        return guardar(obtener(id), r);
    }

    // Baja logica: las citas hacen referencia al servicio
    public void desactivar(Long id) {
        obtener(id).setActivo(false);
    }

    private ServicioCatalogo guardar(ServicioCatalogo s, ServicioRequest r) {
        s.setNombre(r.nombre());
        s.setDescripcion(r.descripcion());
        s.setTarifaBase(r.tarifaBase());
        s.setDuracionMinutos(r.duracionMinutos());
        return repo.save(s);
    }
}