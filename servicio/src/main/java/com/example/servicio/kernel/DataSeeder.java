package com.example.servicio.kernel;

import com.example.servicio.modules.paciente.model.Paciente;
import com.example.servicio.modules.paciente.repository.PacienteRepository;
import com.example.servicio.modules.rol.model.NombreRol;
import com.example.servicio.modules.rol.model.Permiso;
import com.example.servicio.modules.rol.model.Rol;
import com.example.servicio.modules.rol.repository.PermisoRepository;
import com.example.servicio.modules.rol.repository.RolRepository;
import com.example.servicio.modules.usuario.model.Usuario;
import com.example.servicio.modules.usuario.repository.UsuarioRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.boot.CommandLineRunner;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Component;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDate;
import java.util.HashSet;

@Component
@RequiredArgsConstructor
public class DataSeeder implements CommandLineRunner {
    private final RolRepository roles;
    private final PermisoRepository permisos;
    private final UsuarioRepository usuarios;
    private final PacienteRepository pacientes;
    private final PasswordEncoder encoder;

    @Value("${app.seed.password}")
    private String password;

    @Override
    @Transactional
    public void run(String... args) {
        Rol doctor = rol(NombreRol.DOCTOR, "Médico SuperAdmin", "catalog:manage", "user:manage",
                "diagnosis:create", "diagnosis:read", "prescription:create",
                "appointment:manage", "patient:manage", "payment:manage");
        Rol recepcion = rol(NombreRol.RECEPTIONIST, "Recepcionista",
                "appointment:manage", "patient:manage", "payment:manage");
        Rol paciente = rol(NombreRol.PATIENT, "Paciente", "appointment:read_own", "prescription:read_own");

        usuario("doctor@mediturno.local", "Doctor Lopez", doctor);
        usuario("recepcion@mediturno.local", "Abigail Flores", recepcion);
        Usuario u = usuario("paciente@mediturno.local", "Gael Cortes", paciente);

        if (pacientes.findByUsuario_Id(u.getId()).isEmpty()) {
            Paciente p = new Paciente();
            p.setUsuario(u);
            p.setCurpOIdentificacion("DEMO-0001");
            p.setFechaNacimiento(LocalDate.of(2000, 1, 1));
            pacientes.save(p);
        }
    }

    private Rol rol(NombreRol nombre, String descripcion, String... slugs) {
        return roles.findByNombre(nombre).orElseGet(() -> {
            Rol r = new Rol();
            r.setNombre(nombre);
            r.setDescripcion(descripcion);
            var lista = new HashSet<Permiso>();
            for (String slug : slugs) lista.add(permiso(slug));
            r.setPermisos(lista);
            return roles.save(r);
        });
    }

    private Permiso permiso(String slug) {
        return permisos.findBySlug(slug).orElseGet(() -> {
            Permiso p = new Permiso();
            p.setSlug(slug);
            p.setModulo(slug.split(":")[0]);
            return permisos.save(p);
        });
    }

    private Usuario usuario(String email, String nombre, Rol rol) {
        return usuarios.findByEmail(email).orElseGet(() -> {
            Usuario u = new Usuario();
            u.setEmail(email);
            u.setNombreCompleto(nombre);
            u.setPasswordHash(encoder.encode(password));
            u.setRol(rol);
            return usuarios.save(u);
        });
    }
}