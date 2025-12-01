package com.example.examentp.security;

import io.jsonwebtoken.Claims;
import io.jsonwebtoken.JwtBuilder;
import io.jsonwebtoken.Jwts;
import org.springframework.stereotype.Component;

@Component
public class JwtUtil {

    private final String SECRET = "maclefsecretesuperlonguepourHS256examentpdsi3132";

    public JwtBuilder generateToken(String username) {
//methode permet de generer un token en se basant sur username
        return Jwts.builder()
                .setSubject(username);
    }


    public String extractUsername(String token) {
        //methode permet dextraire un username à partir d'un token
        return extractUsername(token, Claims::getSubject);
    }
}
