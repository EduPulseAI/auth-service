package xyz.catuns.edupulse.auth.controller;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import xyz.catuns.edupulse.auth.domain.dto.*;
import xyz.catuns.edupulse.auth.service.AuthService;

@RequiredArgsConstructor
@RestController
@RequestMapping("/api/auth")
@Tag(name = "Auth API")
public class AuthController {

    private final AuthService authService;


    @PostMapping(value = "/login")
    @Operation(
            summary = "Login",
            description = "REST API Post to Login")
    @ApiResponse(
            responseCode = "200",
            description = "HTTP Status OK")
    public ResponseEntity<AuthResponse> login(
            @Valid @RequestBody LoginRequest request
    ) {
        AuthResponse response = authService.login(request);
        return ResponseEntity.status(HttpStatus.OK)
                .body(response);
    }

    @PostMapping(value = "/refresh")
    @Operation(
            summary = "Refresh Token",
            description = "Creates new token with refresh token")
    @ApiResponse(responseCode = "200",description = "HTTP Status OK")
    public ResponseEntity<AuthResponse> verificationToken(
            @RequestBody RefreshTokenRequest request
    ){
        AuthResponse response = authService.verificationToken(request);
        return ResponseEntity.status(HttpStatus.OK).body(response);
    }

    @PostMapping(value = "/signup")
    @Operation(
            summary = "Create User",
            description = "Post CreateUser")
    @ApiResponse(responseCode = "201",description = "HTTP Status CREATED")
    public ResponseEntity<UserResponse> createUser(
            @Valid @RequestBody CreateUserRequest request
    ) {
        UserResponse response = authService.createUser(request, "DEFAULT");
        return ResponseEntity.status(HttpStatus.CREATED).body(response);
    }
}
