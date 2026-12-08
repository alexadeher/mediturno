package com.example.servicio.modules.usuario.service;

import com.example.servicio.modules.rol.model.NombreRol;
import com.example.servicio.modules.rol.repository.RolRepository;
import com.example.servicio.modules.usuario.dto.UsuarioRequest;
import com.example.servicio.modules.usuario.dto.UsuarioResponse;
import com.example.servicio.modules.usuario.model.Usuario;
import com.example.servicio.modules.usuario.repository.UsuarioRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.server.ResponseStatusException;

import java.util.List;

@Service
@RequiredArgsConstructor
@Transactional
public class RecepcionistaService {
    private final UsuarioRepository usuarios;
    private final RolRepository roles;
    private final PasswordEncoder encoder;

    public List<UsuarioResponse> listar() {
        return usuarios.findByRol_Nombre(NombreRol.RECEPTIONIST).stream().map(UsuarioResponse::de).toList();
    }

    public UsuarioResponse crear(UsuarioRequest r) {
        if (r.password() == null || r.password().isBlank()) {
            throw new ResponseStatusException(HttpStatus.BAD_REQUEST, "La contraseña es obligatoria");
        }
        validarEmailLibre(r.email());
        Usuario u = new Usuario();
        u.setRol(roles.findByNombre(NombreRol.RECEPTIONIST).orElseThrow());
        return guardar(u, r);
    }

    public UsuarioResponse actualizar(Long id, UsuarioRequest r) {
        Usuario u = buscar(id);
        if (!u.getEmail().equalsIgnoreCase(r.email())) validarEmailLibre(r.email());
        return guardar(u, r);
    }

    public void desactivar(Long id) {
        buscar(id).setActivo(false);
    }

    // Solo recepcionistas: desde aqui no se puede modificar a un doctor o paciente
    private Usuario buscar(Long id) {
        return usuarios.findById(id)
                .filter(u -> u.getRol().getNombre() == NombreRol.RECEPTIONIST)
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "Recepcionista no encontrado"));
    }

    private void validarEmailLibre(String email) {
        if (usuarios.existsByEmail(email)) {
            throw new ResponseStatusException(HttpStatus.CONFLICT, "El correo ya está registrado");
        }
    }

    private UsuarioResponse guardar(Usuario u, UsuarioRequest r) {
        u.setEmail(r.email());
        u.setNombreCompleto(r.nombreCompleto());
        u.setTelefono(r.telefono());
        if (r.password() != null && !r.password().isBlank()) u.setPasswordHash(encoder.encode(r.password()));
        if (r.activo() != null) u.setActivo(r.activo());
        return UsuarioResponse.de(usuarios.save(u));
    }
}