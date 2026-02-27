package xyz.catuns.edupulse.auth.domain.entity;

public record VerificationTokenId(
        String identifier,
        String token
) {
}
