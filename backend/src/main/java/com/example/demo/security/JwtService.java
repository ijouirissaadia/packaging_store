package com.example.demo.security;

import io.jsonwebtoken.*;
import io.jsonwebtoken.security.Keys;

import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.stereotype.Service;

import javax.crypto.SecretKey;
import java.util.Date;

/*
 * Generates and validates JWT tokens.
 */
@Service
public class JwtService {

    /*
     * Secret key used to sign tokens.
     * In production store in application.properties.
     */
    private final SecretKey secretKey =
            Keys.hmacShaKeyFor(
                    "mySuperSecretKeyForJwtAuthentication123456"
                            .getBytes()
            );

    /*
     * Token validity:
     * 24 hours
     */
    private final long EXPIRATION =
            1000 * 60 * 60 * 24;

    /*
     * Generate JWT token.
     */
    public String generateToken(String email) {

       return Jwts.builder()
        .setSubject(email)
        .setIssuedAt(new Date())
        .setExpiration(new Date(System.currentTimeMillis() + EXPIRATION))
        .signWith(secretKey)
        .compact();
    }

    /*
     * Extract email from token.
     */
    public String extractEmail(String token) {

       return Jwts.parserBuilder()
        .setSigningKey(secretKey)
        .build()
        .parseClaimsJws(token)
        .getBody()
        .getSubject();
    }



    public boolean isTokenValid(String token, UserDetails userDetails) {

    String email = extractEmail(token);

    return email.equals(userDetails.getUsername())
            && !isTokenExpired(token);
}

private boolean isTokenExpired(String token) {

    Date expiration = Jwts.parserBuilder()
            .setSigningKey(secretKey)
            .build()
            .parseClaimsJws(token)
            .getBody()
            .getExpiration();

    return expiration.before(new Date());
}
}
