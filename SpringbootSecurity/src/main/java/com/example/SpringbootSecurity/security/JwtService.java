package com.example.SpringbootSecurity.security;

import io.jsonwebtoken.Claims;
import io.jsonwebtoken.Jws;
import io.jsonwebtoken.Jwts;
import io.jsonwebtoken.SignatureAlgorithm;
import io.jsonwebtoken.security.Keys;
import jakarta.annotation.PostConstruct;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;


import java.security.Key;
import java.util.Date;

@Service
public class JwtService {
    @Value("${jwt.secret}")
    private String jwtSecret;

    @Value("${jwt.expiration-ms}")
    private long expirationMs;

    private Key hmacKey;

    @PostConstruct
    public void init(){
        byte[] keyBytes=jwtSecret.getBytes();
        this.hmacKey= Keys.hmacShaKeyFor(keyBytes);
    }

    public String generateToken(String username, String role){
        Date now=new Date();
        Date exp=new Date(now.getTime()+expirationMs);
        return Jwts.builder()
                .setSubject(username)
                .claim("role",role)
                .setIssuedAt(now)
                .signWith(hmacKey, SignatureAlgorithm.HS256)
                .compact();

    }
    public Jws<Claims> parseToken(String token){
        return Jwts.parser()
                .setSigningKey(hmacKey)
                .build()
                .parseClaimsJws(token);
    }

}
