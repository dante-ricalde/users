package com.example.users.security;

import com.example.users.config.AppProperties;
import io.jsonwebtoken.Jwts;
import io.jsonwebtoken.SignatureAlgorithm;
import io.jsonwebtoken.security.Keys;
import javax.crypto.SecretKey;
import org.springframework.stereotype.Component;

import java.nio.charset.StandardCharsets;
import java.time.Instant;
import java.util.Date;
import java.util.UUID;

@Component
public class JwtUtil {
    private final AppProperties props;

    public JwtUtil(AppProperties props) {
        this.props = props;
    }

    private SecretKey key() {
        // Ensure a proper-sized key from the configured secret
        byte[] bytes = props.getSecurity().getJwtSecret().getBytes(StandardCharsets.UTF_8);
        return Keys.hmacShaKeyFor(bytes);
    }

    public String generateToken(String subject) {
        Instant now = Instant.now();
        return Jwts.builder()
                .setId(UUID.randomUUID().toString())
                .setSubject(subject)
                .setIssuer(props.getSecurity().getJwtIssuer())
                .setIssuedAt(Date.from(now))
                .setExpiration(Date.from(now.plusSeconds(60 * 60 * 24))) // 24h
                .signWith(key(), SignatureAlgorithm.HS256)
                .compact();
    }
}
