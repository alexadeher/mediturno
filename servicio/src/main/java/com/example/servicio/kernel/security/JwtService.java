package com.example.servicio.kernel.security;

import io.jsonwebtoken.Jwts;
import io.jsonwebtoken.security.Keys;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;

import javax.crypto.SecretKey;
import java.nio.charset.StandardCharsets;
import java.util.Date;

@Service
public class JwtService {
    private final SecretKey clave;
    private final long expiracionMs;

    public JwtService(@Value("${app.jwt.secret}") String secreto,
                      @Value("${app.jwt.expiration-ms}") long expiracionMs) {
        this.clave = Keys.hmacShaKeyFor(secreto.getBytes(StandardCharsets.UTF_8));
        this.expiracionMs = expiracionMs;
    }

    public String generar(String email, String rol) {
        long ahora = System.currentTimeMillis();
        return Jwts.builder().subject(email).claim("rol", rol)
                .issuedAt(new Date(ahora)).expiration(new Date(ahora + expiracionMs))
                .signWith(clave).compact();
    }

    public String extraerEmail(String token) {
        return Jwts.parser().verifyWith(clave).build().parseSignedClaims(token).getPayload().getSubject();
    }
}