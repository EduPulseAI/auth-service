package xyz.catuns.edupulse.auth.domain.repository;

import xyz.catuns.edupulse.auth.domain.entity.User;
import xyz.catuns.spring.jwt.domain.repository.UserEntityRepository;

public interface UserRepository extends UserEntityRepository<User> {
}
