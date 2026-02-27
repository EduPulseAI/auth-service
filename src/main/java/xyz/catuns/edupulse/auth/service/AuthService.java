package xyz.catuns.edupulse.auth.service;

import jakarta.validation.Valid;
import xyz.catuns.edupulse.auth.domain.dto.*;

public interface AuthService {
    AuthResponse login(LoginRequest request);

    AuthResponse verificationToken(RefreshTokenRequest request);

    UserResponse createUser(@Valid CreateUserRequest request, String roleName);
}
