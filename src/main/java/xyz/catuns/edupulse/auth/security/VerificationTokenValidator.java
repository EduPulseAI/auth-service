package xyz.catuns.edupulse.auth.security;

import io.jsonwebtoken.Claims;
import jakarta.transaction.Transactional;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Component;
import xyz.catuns.edupulse.auth.domain.entity.VerificationToken;
import xyz.catuns.edupulse.auth.domain.repository.VerificationTokenRepository;
import xyz.catuns.spring.jwt.core.exception.TokenValidationException;
import xyz.catuns.spring.jwt.core.provider.TokenValidator;

import java.util.Date;

@Component
@RequiredArgsConstructor
@Transactional()
public class VerificationTokenValidator implements TokenValidator<VerificationToken> {

    private final VerificationTokenRepository repository;

    @Override
    public VerificationToken apply(Claims claims) {
        if (claims.getExpiration().before(new Date())) {
            throw new TokenValidationException("token has expired claims");
        }
        String identifier = (String) claims.get("identifier");
        return repository.findAllByIdentifierAndNotExpired(identifier)
                .stream().findFirst()
                .orElseThrow(() -> new TokenValidationException("No refresh token found"));
    }
}
