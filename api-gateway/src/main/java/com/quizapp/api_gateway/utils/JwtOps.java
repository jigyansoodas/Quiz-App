package com.quizapp.api_gateway.utils;

import com.quizapp.api_gateway.config.JwtProperties;
import io.jsonwebtoken.Claims;
import io.jsonwebtoken.Jwts;
import io.jsonwebtoken.security.Keys;
import java.util.Date;
import lombok.AllArgsConstructor;
import org.springframework.stereotype.Component;

@Component
@AllArgsConstructor
public class JwtOps {
  private final JwtProperties jwtProperties;

  public String generateToken(String username, String role) {
    return Jwts.builder()
        .setSubject(username)
        .claim("roles", role)
        .setIssuedAt(new Date())
        .setExpiration(new Date(System.currentTimeMillis() + jwtProperties.getExpiry()))
        .signWith(Keys.hmacShaKeyFor(jwtProperties.getSecret().getBytes()))
        .compact();
  }

  public Claims parseToken(String token) {
    return Jwts.parserBuilder()
        .setSigningKey(jwtProperties.getSecret().getBytes())
        .build()
        .parseClaimsJws(token)
        .getBody();
  }
}
