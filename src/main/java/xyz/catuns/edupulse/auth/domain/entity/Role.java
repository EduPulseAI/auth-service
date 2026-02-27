package xyz.catuns.edupulse.auth.domain.entity;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import xyz.catuns.spring.jwt.domain.entity.RoleEntity;

@Getter
@Setter
@NoArgsConstructor
@Entity
@Table(name = "roles")
public class Role extends RoleEntity {

    @Column(name = "description")
    private String description;

    public Role(String name) {
        this.name = this.slug(name);
    }

}
