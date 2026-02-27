package xyz.catuns.edupulse.auth.domain.entity;

public record AccountId(
        String provider,
        String providerAccountId
) {
}
