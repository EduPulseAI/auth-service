package xyz.catuns.edupulse.auth.domain.dto;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotNull;

public record LoginRequest(
        @Email String email,
        @NotNull String password
) {
}
