package xyz.catuns.edupulse.auth.domain.entity;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;
import org.hibernate.annotations.CreationTimestamp;
import org.hibernate.annotations.UpdateTimestamp;

import java.time.LocalDateTime;

@Getter
@Setter
@Entity
@Table(name = "accounts")
@IdClass(AccountId.class)
public class Account {

    @Id
    private String provider;
    @Id
    @Column(name = "\"providerAccountId\"")
    private String providerAccountId;

    @Column(name = "refresh_token")
    private String refreshToken;
    @Column(name = "access_token")
    private String accessToken;
    @Column(name = "expires_at")
    private Integer expiresAt;  // Unix timestamp

    @Column(name = "token_type")
    private String tokenType;
    @Column(name = "scope")
    private String scope;
    @Column(name = "id_token")
    private String idToken;
    @Column(name = "session_state")
    private String sessionState;

    @ManyToOne
    @JoinColumn(name = "\"userId\"")
    private User user;

    @CreationTimestamp
    @JoinColumn(name = "\"createdAt\"")
    private LocalDateTime createdAt;

    @UpdateTimestamp
    @JoinColumn(name = "\"updatedAt\"")
    private LocalDateTime updatedAt;


}
