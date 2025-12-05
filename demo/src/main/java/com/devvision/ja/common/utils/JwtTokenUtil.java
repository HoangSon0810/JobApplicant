package com.devvision.ja.common.utils;

import com.devvision.ja.modules.applicant.model.Role;
import io.jsonwebtoken.Claims;
import io.jsonwebtoken.Jwts;

import io.jsonwebtoken.security.Keys;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;

import javax.crypto.SecretKey;
import java.nio.charset.StandardCharsets;
import java.security.Key;
import java.util.Date;

@Component
public class JwtTokenUtil {

    @Value("${jwt.secret}")
    private String secret;

    @Value("${jwt.expiration:3600}")
    private long expiration;

    private SecretKey getSigningKey(){
        byte[] keyBytes = secret.getBytes(StandardCharsets.UTF_8);
        return Keys.hmacShaKeyFor(keyBytes);
    }

    public String generateToken(String userId, Role role){
       long nowMillis = System.currentTimeMillis();
       Date now = new Date(nowMillis);
       Date expiryDate = new Date(nowMillis + expiration * 1000L);

       return Jwts.builder()
               .id(java.util.UUID.randomUUID().toString())
               .subject(userId)
               .claim("role",role)
               .issuedAt(now)
               .expiration(expiryDate)
               .signWith(getSigningKey())
               .compact();
    }

    private Claims getClaims(String token){
        return Jwts.parser()
                .verifyWith(getSigningKey())
                .build()
                .parseSignedClaims(token)
                .getPayload();
    }

    public String getRole(String token){
        return getClaims(token).getSubject();
    }

    public String getUserId(String token){
        return getClaims(token).getSubject();
    }

    public boolean isValid(String token){
        try{
            getClaims(token);
            return true;
        } catch (Exception e){
            return false;
        }
    }
}
