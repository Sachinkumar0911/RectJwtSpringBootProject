package com.auth.service.security;

import javax.crypto.SecretKey;
import java.nio.charset.StandardCharsets;
import java.time.Instant;
import java.util.Date;
import java.util.List;
import java.util.Map;
import java.util.UUID;
import java.util.stream.Collectors;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;

import com.auth.service.entities.Role;
import com.auth.service.entities.User;

import io.jsonwebtoken.Claims;
import io.jsonwebtoken.Jws;
import io.jsonwebtoken.JwtException;
import io.jsonwebtoken.Jwts;
import io.jsonwebtoken.SignatureAlgorithm;
import io.jsonwebtoken.security.Keys;

@Service
public class JwtService {

    private final SecretKey secretKey;
    private final long accessTtlSeconds;
    private final long refreshTtlSeconds;
    private final String issuer;

    public JwtService(
            @Value("${security.jwt.secret}") String secret,
            @Value("${security.jwt.access-ttl-seconds}") long accessTtlSeconds,
            @Value("${security.jwt.refresh-ttl-seconds}") long refreshTtlSeconds,
            @Value("${security.jwt.issuer}") String issuer) {

        if (secret == null || secret.length() < 64) {
            throw new IllegalArgumentException("Invalid secret");
        }

        this.secretKey = Keys.hmacShaKeyFor(secret.getBytes(StandardCharsets.UTF_8));
        this.accessTtlSeconds = accessTtlSeconds;
        this.refreshTtlSeconds = refreshTtlSeconds;
        this.issuer = issuer;

    }

    //generate token
  public String generateAccessToken(User user) {

    Instant now = Instant.now();

    List<String> roles = user.getRoles() == null
            ? List.of()
            : user.getRoles()
                  .stream()
                  .map(Role::getName)
                  .collect(Collectors.toList());

    return Jwts.builder()
            .id(UUID.randomUUID().toString())
            .subject(String.valueOf(user.getId()))
            .issuer(issuer)
            .issuedAt(Date.from(now))
            .expiration(Date.from(now.plusSeconds(accessTtlSeconds)))
            .claims(Map.of(
                    "email", user.getEmail(),
                    "roles", roles,
                    "typ", "access"
            ))
           // .signWith(secretKey, SignatureAlgorithm.HS512)
            .signWith(secretKey) 
           .compact();   //  VERY IMPORTANT
}
// generaye refresh token

  public String generateRefreshToken(User user, String jti) {

    Instant now = Instant.now();

    return Jwts.builder()
            .id(jti != null ? jti : UUID.randomUUID().toString())
            .subject(String.valueOf(user.getId()))
            .issuer(issuer)
            .issuedAt(Date.from(now))
            .expiration(Date.from(now.plusSeconds(refreshTtlSeconds)))
            .claims(Map.of(
                    "typ", "refresh"
            ))
            //.signWith(secretKey, SignatureAlgorithm.HS512)
            .signWith(secretKey)
            .compact();
}

//parse the token
public Jws<Claims> parse(String token) {
    try {
        return Jwts.parser()
                .verifyWith(secretKey)
                .build()
                .parseSignedClaims(token);
    } catch (JwtException e) {
        throw e; // you can customize later
    }
}
 // check is access token
public boolean isAccessToken(String token) {
    try {
        Claims c = parse(token).getPayload();
        return "access".equals(String.valueOf(c.get("typ")));
    } catch (Exception e) {
        return false;
    }
}

// check is refresh token
public boolean isRefreshToken(String token) {
    try {
        Claims c = parse(token).getPayload();
        return "refresh".equals(String.valueOf(c.get("typ")));
    } catch (Exception e) {
        return false;
    }
}

public UUID getUserId(String token) {
    try {
        Claims c = parse(token).getPayload();
        String subject = c.getSubject();

        if (subject == null || subject.isBlank()) {
            throw new RuntimeException("Invalid token: subject is missing");
        }

        return UUID.fromString(subject);

    } catch (Exception e) {
        throw new RuntimeException("Invalid or expired token", e);
    }
}

public String getJti(String token){
    return parse(token).getPayload().getId();
}
}