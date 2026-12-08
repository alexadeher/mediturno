package com.example.servicio.modules.paciente.service;

import com.example.servicio.modules.paciente.dto.PacienteRequest;
import com.example.servicio.modules.paciente.dto.PacienteResponse;
import com.example.servicio.modules.paciente.model.Paciente;
import com.example.servicio.modules.paciente.repository.PacienteRepository;
import com.example.servicio.modules.rol.model.NombreRol;
import com.example.servicio.modules.rol.repository.RolRepository;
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
public class PacienteService {
    private final PacienteRepository pacientes;
    private final UsuarioRepository usuarios;
    private final RolRepository roles;
    private final PasswordEncoder encoder;

    public List<PacienteResponse> listar() {
        return pacientes.findAll().stream().map(PacienteResponse::de).toList();
    }

    public PacienteResponse obtener(Long id) {
        return PacienteResponse.de(buscar(id));
    }

    public PacienteResponse crear(PacienteRequest r) {
        validarCurp(r.curpOIdentificacion());
        Paciente p = new Paciente();
        if (r.email() != null && !r.email().isBlank()) p.setUsuario(crearCuenta(r));
        return guardar(p, r);
    }

    public PacienteResponse actualizar(Long id, PacienteRequest r) {
        Paciente p = buscar(id);
        if (!p.getCurpOIdentificacion().equalsIgnoreCase(r.curpOIdentificacion())) {
            validarCurp(r.curpOIdentificacion());
        }
        return guardar(p, r);
    }

    private Usuario crearCuenta(PacienteRequest r) {
        if (r.password() == null) throw error(HttpStatus.BAD_REQUEST, "Falta la contraseña de la cuenta");
        if (usuarios.existsByEmail(r.email())) throw error(HttpStatus.CONFLICT, "El correo ya está registrado");
        Usuario u = new Usuario();
        u.setEmail(r.email());
        u.setPasswordHash(encoder.encode(r.password()));
        u.setNombreCompleto(r.nombreCompleto());
        u.setTelefono(r.telefono());
        u.setRol(roles.findByNombre(NombreRol.PATIENT).orElseThrow());
        return usuarios.save(u);
    }

    private Paciente buscar(Long id) {
        return pacientes.findById(id).orElseThrow(() -> error(HttpStatus.NOT_FOUND, "Paciente no encontrado"));
    }

    private void validarCurp(String curp) {
        if (pacientes.existsByCurpOIdentificacion(curp)) {
            throw error(HttpStatus.CONFLICT, "La CURP o identificación ya está registrada");
        }
    }

    private PacienteResponse guardar(Paciente p, PacienteRequest r) {
        p.setNombreCompleto(r.nombreCompleto());
        p.setTelefono(r.telefono());
        p.setCurpOIdentificacion(r.curpOIdentificacion());
        p.setFechaNacimiento(r.fechaNacimiento());
        p.setTipoSangre(r.tipoSangre());
        p.setAlergias(r.alergias());
        p.setContactoEmergencia(r.contactoEmergencia());
        return PacienteResponse.de(pacientes.save(p));
    }

    private ResponseStatusException error(HttpStatus estado, String mensaje) {
        return new ResponseStatusException(estado, mensaje);
    }
}