package xyz.catuns.edupulse.auth.domain.entity;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;

import java.time.Instant;

@Getter
@Setter
@Entity
@Table(name = "verification_tokens")
@IdClass(VerificationTokenId.class)
public class VerificationToken {

    @Id
    @Column(name = "identifier", nullable = false)
    protected String identifier;

    @Id
    @Column(name = "token", nullable = false, unique = true)
    protected String token;

    @Column(name = "expires", nullable = false)
    protected Instant expires;

    @Column(name = "issued_at", nullable = false)
    protected Instant issuedAt;

    public boolean isExpired() {
        return Instant.now().isAfter(this.expires);
    }

}
