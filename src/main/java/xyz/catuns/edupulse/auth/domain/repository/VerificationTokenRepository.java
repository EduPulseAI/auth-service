package xyz.catuns.edupulse.auth.domain.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import xyz.catuns.edupulse.auth.domain.entity.VerificationToken;
import xyz.catuns.edupulse.auth.domain.entity.VerificationTokenId;

import java.time.Instant;
import java.util.List;
import java.util.Optional;

public interface VerificationTokenRepository extends JpaRepository<VerificationToken, VerificationTokenId> {

    @Query("SELECT r FROM VerificationToken r " +
            "WHERE r.identifier = :identifier " +
            " AND r.expires >= CURRENT_TIMESTAMP ")
    List<VerificationToken> findAllByIdentifierAndNotExpired(@Param("identifier") String identifier);

    Optional<VerificationToken> findByToken(String token);

    void deleteByToken(String token);

    boolean existsByToken(String token);

    void deleteAllByIdentifierAndExpiresBefore(@Param("identifier") String id, @Param("expires") Instant expires);
}
