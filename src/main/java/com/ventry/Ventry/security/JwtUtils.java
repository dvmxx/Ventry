package com.ventry.Ventry.security;

import java.nio.charset.StandardCharsets;
import java.util.Date;

import javax.crypto.SecretKey;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;

import io.jsonwebtoken.Jwts;
import io.jsonwebtoken.io.Decoders;
import io.jsonwebtoken.security.Keys;

@Component
public class JwtUtils {

    private final SecretKey key;
    private final int jwtExpirationMs;

    // Constructor to inject application property values
    public JwtUtils(@Value("${jwt.secret}") String jwtSecret, @Value("${jwt.expiration}") int jwtExpirationMs) {

        this.jwtExpirationMs = jwtExpirationMs;

        // Decoding the base64 secret and creating a key
        byte[] keyBytes = Decoders.BASE64.decode(jwtSecret);
        this.key = Keys.hmacShaKeyFor(keyBytes);

    }

    public String generateJwtToken(String username) {
        return Jwts.builder()
                .subject(username)
                .issuedAt(new Date())
                // Sets expiration to the current time plus the application propertie in ms
                .expiration(new Date(new Date().getTime() + jwtExpirationMs))
                // Sign the JWT with the secret key
                .signWith(key)
                .compact();
    }

    public String getUserFromJwtToken(String token) {
        return Jwts.parser()
                .verifyWith(key)
                .build()
                .parseSignedClaims(token)
                .getPayload()
                .getSubject();
    }

    public boolean validateJwtToken(String token) {
        // Try to parse the token
        try {
            Jwts.parser().verifyWith(key).build().parseSignedClaims(token);
            return true;
        } catch (Exception e) {
            // Throw an exception if the token cannot be parsed
            System.out.println(e);
        }
        return false;
    }

    public int getJwtExpirationMs() {
        return jwtExpirationMs;
    }
}
