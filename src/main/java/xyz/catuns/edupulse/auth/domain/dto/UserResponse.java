package xyz.catuns.edupulse.auth.domain.dto;

import java.util.List;
import java.util.UUID;

public record UserResponse(
        UUID id,
        String name,
        String email,
        String image,
        List<String> roles
) {
}
