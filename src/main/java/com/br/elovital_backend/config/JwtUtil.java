package com.br.elovital_backend.config;

import io.jsonwebtoken.Claims;
import io.jsonwebtoken.Jwts;
import io.jsonwebtoken.security.Keys;
import org.springframework.stereotype.Component;

import javax.crypto.SecretKey;
import java.util.Date;

@Component
public class JwtUtil {

    private final SecretKey chave = Keys.hmacShaKeyFor("elovital-chave-secreta-256-bits!!".getBytes());

    private final long EXPIRACAO = 1000 * 60 * 60 * 10;

    public String gerarToken(String email, String tipo) {
        return Jwts.builder().subject(email).claim("tipo", tipo).issuedAt(new Date()).expiration(new Date(System.currentTimeMillis() + EXPIRACAO)).signWith(chave).compact();
    }

    public String extrairEmail(String token) {
        return extrairClaims(token).getSubject();
    }

    public String extrairTipo(String token) {
        return extrairClaims(token).get("tipo", String.class);
    }

    public boolean isValidToken(String token) {
        try {
            extrairClaims(token);
            return true;
        } catch (Exception e) {
            return false;
        }
    }

    private Claims extrairClaims(String token) {
        return Jwts.parser().verifyWith(chave).build().parseSignedClaims(token).getPayload();
    }
}