package com.example.servicio.modules.catalogo.service;

import com.example.servicio.modules.catalogo.dto.MedicamentoRequest;
import com.example.servicio.modules.catalogo.model.Medicamento;
import com.example.servicio.modules.catalogo.repository.MedicamentoRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.server.ResponseStatusException;

import java.util.List;

@Service
@RequiredArgsConstructor
@Transactional
public class MedicamentoService {
    private final MedicamentoRepository repo;

    public List<Medicamento> listar(String nombre) {
        return nombre == null ? repo.findAll() : repo.findByNombreGenericoContainingIgnoreCase(nombre);
    }

    public Medicamento obtener(Long id) {
        return repo.findById(id).orElseThrow(
                () -> new ResponseStatusException(HttpStatus.NOT_FOUND, "Medicamento no encontrado"));
    }

    public Medicamento crear(MedicamentoRequest r) {
        return guardar(new Medicamento(), r);
    }

    public Medicamento actualizar(Long id, MedicamentoRequest r) {
        return guardar(obtener(id), r);
    }

    public void eliminar(Long id) {
        repo.delete(obtener(id));
    }

    private Medicamento guardar(Medicamento m, MedicamentoRequest r) {
        m.setNombreGenerico(r.nombreGenerico());
        m.setNombreComercial(r.nombreComercial());
        m.setPresentacion(r.presentacion());
        m.setIndicacionesBase(r.indicacionesBase());
        return repo.save(m);
    }
}