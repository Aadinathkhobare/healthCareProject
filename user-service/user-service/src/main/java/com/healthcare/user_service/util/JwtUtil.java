package com.healthcare.user_service.util;

import io.jsonwebtoken.*;
import io.jsonwebtoken.security.Keys;
import org.springframework.stereotype.Component;

import java.security.Key;
import java.util.Date;

@Component
public class JwtUtil {


    private static final String SECRET_KEY = "MySuperSecretKeyForJwtTokenMySuperSecretKeyForJwtToken"; // 64-bit key
    private static final long EXPIRATION_TIME = 86400000; // 1 day

    private final Key key = Keys.hmacShaKeyFor(SECRET_KEY.getBytes());


    public String generateToken(String username,String role){
        return Jwts.builder()
                .setSubject(username)
                .claim("role",role)
                .setIssuedAt(new Date())
                .setExpiration(new Date(System.currentTimeMillis()+EXPIRATION_TIME))
                .signWith(key, SignatureAlgorithm.HS256)
                .compact();
    }

    public String extractUsername(String token) {

        return  parseClaims(token).getSubject();
    }

    public String extractRole(String token){
        return (String) parseClaims("token").get("role");
    }


    public boolean validateToken(String token,String username){

        try{
            final String extractedUsername = extractUsername(token);
            return (extractedUsername.equals(username) && !isTokenExpired(token));
        }catch (Exception e){
            return  false;
        }
    }

    private boolean isTokenExpired(String token) {

        return  parseClaims(token).getExpiration().before(new Date());
    }

    private Claims parseClaims(String token){
        return  Jwts.parserBuilder()
                .setSigningKey(key)
                .build()
                .parseClaimsJws(token)
                .getBody();

    }


}
