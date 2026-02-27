package xyz.catuns.edupulse.auth.domain.entity;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;

import java.time.LocalDateTime;

@Getter
@Setter
@Entity
@Table(name = "sessions")
public class Session {

    @Id
    private String id;

    @Column(name = "\"sessionToken\"", unique = true)
    private String sessionToken;
    private LocalDateTime expires;

    @ManyToOne
    @JoinColumn(name = "\"userId\"")
    private User user;

}
