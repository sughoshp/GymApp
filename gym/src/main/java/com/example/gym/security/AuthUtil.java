package com.example.gym.security;

import com.example.gym.user.User;
import io.jsonwebtoken.Jwts;
import io.jsonwebtoken.security.Keys;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;

import javax.crypto.SecretKey;
import java.nio.charset.StandardCharsets;
import java.util.Date;

@Component
public class AuthUtil {
//    @Value("${jwt.secretKey}")
    private String jwtSecretKey="qqweqwv2evsee123d1dadwd32d2dqIUBFouwd99w3d32393fh29ncn23ifygv283";

    private SecretKey getSecretKey(){
        return Keys.hmacShaKeyFor(jwtSecretKey.getBytes(StandardCharsets.UTF_8));
    }

    public String generateToken(User user){
        return Jwts.builder()
                .subject(user.getUsername())
                .claim("userID", user.getId())
                .issuedAt(new Date())
                .expiration(new Date(System.currentTimeMillis()+ 1000* 60 * 10))
                .signWith(getSecretKey())
                .compact();
    }

    public String getUsernameFromToken(String jwtToken) {
        try {
            return Jwts.parser()
                    .verifyWith(getSecretKey())
                    .build()
                    .parseSignedClaims(jwtToken)
                    .getPayload().getSubject();
        } catch (Exception e) {
            // Handle token parsing exceptions
            return e.getMessage();
        }


    }
}
