package com.example.servicio.modules.auth.controller;

import com.example.servicio.kernel.ApiResponse;
import com.example.servicio.kernel.security.JwtService;
import com.example.servicio.modules.auth.dto.LoginRequest;
import com.example.servicio.modules.auth.dto.LoginResponse;
import com.example.servicio.modules.usuario.model.Usuario;
import com.example.servicio.modules.usuario.repository.UsuarioRepository;
import jakarta.validation.Valid;
import org.springframework.security.authentication.BadCredentialsException;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/auth")
public class AuthController {
    private final UsuarioRepository usuarios;
    private final PasswordEncoder encoder;
    private final JwtService jwt;

    public AuthController(UsuarioRepository usuarios, PasswordEncoder encoder, JwtService jwt) {
        this.usuarios = usuarios;
        this.encoder = encoder;
        this.jwt = jwt;
    }

    @PostMapping("/login")
    public ApiResponse<LoginResponse> login(@Valid @RequestBody LoginRequest req) {
        Usuario u = usuarios.findByEmail(req.email())
                .filter(Usuario::isActivo)
                .filter(x -> encoder.matches(req.password(), x.getPasswordHash()))
                .orElseThrow(() -> new BadCredentialsException("Credenciales inválidas"));
        String rol = u.getRol().getNombre().name();
        return ApiResponse.ok("Sesión iniciada",
                new LoginResponse(jwt.generar(u.getEmail(), rol), u.getNombreCompleto(), rol));
    }
}