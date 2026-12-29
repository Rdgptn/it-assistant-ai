package com.itassistant.security;

import com.itassistant.model.User;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.security.oauth2.jose.jws.MacAlgorithm;
import org.springframework.security.oauth2.jwt.JwsHeader;
import org.springframework.security.oauth2.jwt.JwtClaimsSet;
import org.springframework.security.oauth2.jwt.JwtEncoder;
import org.springframework.security.oauth2.jwt.JwtEncoderParameters;
import org.springframework.stereotype.Service;

import java.time.Duration;
import java.time.Instant;

/** Emite o token de acesso. */
@Service
public class TokenService {

    private final JwtEncoder encoder;
    private final long hours;

    /** Recebe o assinador e a validade configurada. */
    public TokenService(JwtEncoder encoder, @Value("${security.jwt.hours}") long hours) {
        this.encoder = encoder;
        this.hours = hours;
    }

    /** Gera o token com o id e o perfil do usuário. */
    public String generate(User user) {
        Instant now = Instant.now();
        JwtClaimsSet.Builder claimsBuilder = JwtClaimsSet.builder()
                .subject(String.valueOf(user.getId()))
                .claim("role", user.getRole().name())
                .issuedAt(now)
                .expiresAt(now.plus(Duration.ofHours(hours)));
        if (user.getDepartment() != null && !user.getDepartment().isBlank()) {
            claimsBuilder.claim("department", user.getDepartment());
        }
        JwtClaimsSet claims = claimsBuilder.build();
        JwsHeader header = JwsHeader.with(MacAlgorithm.HS256).build();
        return encoder.encode(JwtEncoderParameters.from(header, claims)).getTokenValue();
    }
}
