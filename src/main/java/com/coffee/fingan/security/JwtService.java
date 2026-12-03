package com.coffee.fingan.security;

import com.coffee.fingan.entity.User;
import io.jsonwebtoken.Claims;
import io.jsonwebtoken.JwtException;
import io.jsonwebtoken.Jwts;
import io.jsonwebtoken.io.Decoders;
import io.jsonwebtoken.security.Keys;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;

import javax.crypto.SecretKey;

import java.util.Date;
import java.util.UUID;


@Service
public class JwtService {
    private final SecretKey secret;
    private final Long expiration;
    public JwtService(@Value("${jwt.security}") String secret,@Value("${jwt.expiration}") Long expiration) {
        this.secret = Keys.hmacShaKeyFor(Decoders.BASE64.decode(secret));
        this.expiration = expiration;
    }


    public String generateToken(User user){
        return Jwts.builder().subject(user.getId().toString())
                .claim("email", user.getEmail())
                .claim("role",user.getRole().name())
                .issuedAt(new Date())
                .expiration(new Date(new Date().getTime()+expiration))
                .signWith(secret)
                .compact();
    }

    public Boolean isTokenValid(String token){
        try {
            getClaimsFromToken(token);
            return  true;


        }catch (JwtException | IllegalArgumentException e){
            return false;

        }
    }

    public UUID extractUserId(String token){
        return UUID.fromString(getClaimsFromToken(token).getSubject());
    }

    public Long extractExpiration(String token) {
        return getClaimsFromToken(token).getExpiration().getTime();
    }

    private Claims getClaimsFromToken(String token){
        return Jwts.parser().verifyWith(secret).build().parseSignedClaims(token).getPayload();
    }




}

