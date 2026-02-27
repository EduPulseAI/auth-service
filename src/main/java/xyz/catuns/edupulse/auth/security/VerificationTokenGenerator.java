package xyz.catuns.edupulse.auth.security;

import io.jsonwebtoken.JwtBuilder;
import org.springframework.stereotype.Component;
import xyz.catuns.edupulse.auth.domain.entity.VerificationToken;
import xyz.catuns.spring.jwt.core.exception.TokenValidationException;
import xyz.catuns.spring.jwt.core.provider.TokenGenerator;

@Component
public class VerificationTokenGenerator implements TokenGenerator<VerificationToken> {
    @Override
    public void accept(JwtBuilder jwtBuilder, VerificationToken verificationToken) {
        String identifier = verificationToken.getIdentifier();
        if (identifier == null || identifier.isBlank()) {
            throw new TokenValidationException("refresh token identifier is empty");
        }
        jwtBuilder.claim("identifier", identifier);
    }
}
