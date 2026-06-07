package com.user.config;

import java.security.Key;
import java.util.Date;

import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.stereotype.Component;

import io.jsonwebtoken.Claims;
import io.jsonwebtoken.Jwts;
import io.jsonwebtoken.security.Keys;

@Component
public class JwtUtil {

    // 🔐 Secret key (Base64 recommended for production)
    private final String secret = "mysecretkeymysecretkeymysecretkey";

    // 🔑 Convert secret string → Key object (reusable method)
    private Key getKey() {
        return Keys.hmacShaKeyFor(secret.getBytes());
    }

    // 🚀 Generate JWT token
    public String generateToken(String username) {
        return Jwts.builder()
                .setSubject(username) // 👤 store username
                .setIssuedAt(new Date()) // 🕒 token creation time
                .setExpiration(new Date(System.currentTimeMillis() + 1000 * 60 * 60)) // ⏳ 1 hour expiry
                .signWith(getKey()) // 🔐 sign with secret key
                .compact(); // 🎯 final token
    }

    // 🔍 Extract username from token (FIXED METHOD)
    public String extractUsername(String token) {
        return extractAllClaims(token).getSubject();
    }

    // 🔍 Extract all claims (core method)
    public Claims extractAllClaims(String token) {
        return Jwts.parserBuilder()
                .setSigningKey(getKey()) // 🔐 same key used for verification
                .build()
                .parseClaimsJws(token) // 🔍 validate + parse token
                .getBody(); // 📦 return payload (claims)
    }

    // ⏳ Check if token expired
    public boolean isTokenExpired(String token) {
        return extractAllClaims(token)
                .getExpiration()
                .before(new Date());
    }

    // ✅ Validate token
    public boolean validateToken(String token, UserDetails userDetails) {

        final String username = extractUsername(token);

        return (username.equals(userDetails.getUsername()) // ✔ username match
                && !isTokenExpired(token)); // ✔ not expired
    }
}