package xyz.catuns.edupulse.auth.service.impl;

import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.security.authentication.AuthenticationProvider;
import org.springframework.security.authentication.BadCredentialsException;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.Authentication;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import xyz.catuns.edupulse.auth.domain.dto.*;
import xyz.catuns.edupulse.auth.domain.entity.Role;
import xyz.catuns.edupulse.auth.domain.entity.User;
import xyz.catuns.edupulse.auth.domain.entity.VerificationToken;
import xyz.catuns.edupulse.auth.domain.mapper.UserMapper;
import xyz.catuns.edupulse.auth.domain.repository.RoleRepository;
import xyz.catuns.edupulse.auth.domain.repository.UserRepository;
import xyz.catuns.edupulse.auth.domain.repository.VerificationTokenRepository;
import xyz.catuns.edupulse.auth.service.AuthService;
import xyz.catuns.spring.base.exception.controller.NotFoundException;
import xyz.catuns.spring.jwt.core.exception.TokenValidationException;
import xyz.catuns.spring.jwt.core.model.JwtToken;
import xyz.catuns.spring.jwt.core.provider.TokenProvider;

import java.time.Instant;

@Service
@RequiredArgsConstructor
@Slf4j
@Transactional
public class AuthServiceImpl implements AuthService {

    /* mappers */
    private final UserMapper userMapper;

    /* providers */
    private final AuthenticationProvider provider;
    private final TokenProvider<Authentication> authTokenProvider;
    private final TokenProvider<VerificationToken> verificationTokenProvider;

    /* repositories */
    private final VerificationTokenRepository verificationTokenRepository;
    private final UserRepository userRepository;
    private final RoleRepository roleRepository;

    private final PasswordEncoder passwordEncoder;

    @Override
    public AuthResponse login(LoginRequest request) {
        Authentication auth = authenticate(request);
        JwtToken token = authTokenProvider.generate(auth);

        // Generate refresh token
        User user = (User) auth.getPrincipal();
        VerificationToken verificationToken = buildVerificationToken(user);

        // remove expired refresh tokens
        verificationTokenRepository.deleteAllByIdentifierAndExpiresBefore(
                user.getUsername(),
                Instant.now()
        );

        return new AuthResponse(
                token,
                userMapper.toResponse(user),
                verificationToken.getToken()
        );
    }

    @Override
    public AuthResponse verificationToken(RefreshTokenRequest request) {
        VerificationToken validatedToken = verificationTokenRepository.findByToken(request.token())
                .orElseThrow(() -> new NotFoundException("No refresh token found"));
        if(validatedToken.isExpired()) {
            verificationTokenRepository.delete(validatedToken);
            throw new TokenValidationException("refresh token is expired");
        }

        // build user jwt token
        User user = userRepository.findByEmail(validatedToken.getIdentifier())
                .orElseThrow(() -> new BadCredentialsException("User not found by token identifier"));
        Authentication auth = UsernamePasswordAuthenticationToken
                .authenticated(user, user.getPassword(), user.getAuthorities());
        JwtToken token = authTokenProvider.generate(auth);

        return new AuthResponse(
                token,
                userMapper.toResponse(user),
                validatedToken.getToken()
        );
    }

    @Override
    public UserResponse createUser(CreateUserRequest request, String roleName) {
        Role role = roleRepository.findByName(roleName)
                .orElseGet(() -> roleRepository.save(new Role(roleName)));

        User newUser = userMapper.toEntity(request);
        newUser.setPassword(passwordEncoder.encode(request.password()));
        newUser.addRole(role);

        newUser = userRepository.save(newUser);
        return userMapper.toResponse(newUser);
    }

    private VerificationToken buildVerificationToken(User principal) {

        VerificationToken verificationToken = new VerificationToken();
        verificationToken.setIdentifier(principal.getUsername());

        JwtToken jwtToken = verificationTokenProvider.generate(verificationToken);
        verificationToken.setToken(jwtToken.value());
        verificationToken.setExpires(jwtToken.expiration());
        verificationToken.setIssuedAt(jwtToken.issuedAt());

        return verificationTokenRepository.save(verificationToken);
    }

    private Authentication authenticate(LoginRequest request) {
        return provider.authenticate(
                UsernamePasswordAuthenticationToken.unauthenticated(
                        request.email(),
                        request.password()
                )
        );
    }
}
