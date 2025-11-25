package com.transport.Tranpost.util;


import io.jsonwebtoken.Claims;
import io.jsonwebtoken.Jwts;
import io.jsonwebtoken.SignatureAlgorithm;
import org.springframework.stereotype.Component;

import java.util.Date;

@Component
public class JwtUtil {
    private final String Secret = "qvR0YD4fC2s09GoUzebIIPbRDXQZpH6lB6+35q5GcR8=";
    public String generateToken(String username)
    {
        return Jwts.builder()
                .setSubject(username)
                .setIssuedAt(new Date())
                .setExpiration(new Date(System.currentTimeMillis()+24*60*60*1000))
                .signWith(SignatureAlgorithm.HS256,Secret)
                .compact();
    }
    public Claims getClaims(String token)
    {
        return Jwts.parserBuilder()
                .setSigningKey(Secret)
                .build()
                .parseClaimsJws(token)
                .getBody();
    }
    public String extractUsername(String token)
    {
        return getClaims(token).getSubject();
    }

    public boolean isTokenValid(String token)
    {
        return getClaims(token).getExpiration().after(new Date());
    }
}
