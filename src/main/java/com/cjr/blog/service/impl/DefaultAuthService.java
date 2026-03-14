package com.cjr.blog.service.impl;

import com.cjr.blog.dto.request.LoginRequest;
import com.cjr.blog.dto.response.LoginResponse;
import com.cjr.blog.domain.entity.AdminUser;
import com.cjr.blog.domain.repository.AdminUserRepository;
import com.cjr.blog.security.JwtService;
import com.cjr.blog.service.AuthService;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;

import java.time.OffsetDateTime;

import static org.springframework.http.HttpStatus.UNAUTHORIZED;

@Service
public class DefaultAuthService implements AuthService {

    private final AdminUserRepository adminUserRepository;
    private final PasswordEncoder passwordEncoder;
    private final JwtService jwtService;

    public DefaultAuthService(AdminUserRepository adminUserRepository,
                              PasswordEncoder passwordEncoder,
                              JwtService jwtService) {
        this.adminUserRepository = adminUserRepository;
        this.passwordEncoder = passwordEncoder;
        this.jwtService = jwtService;
    }

    @Override
    public LoginResponse login(LoginRequest request) {
        AdminUser adminUser = adminUserRepository.findByUsernameAndEnabledTrue(request.username())
                .orElseThrow(() -> new ResponseStatusException(UNAUTHORIZED, "Invalid username or password"));

        boolean matched = adminUser.getPasswordHash().startsWith("$2")
                ? passwordEncoder.matches(request.password(), adminUser.getPasswordHash())
                : adminUser.getPasswordHash().equals(request.password());

        if (!matched) {
            throw new ResponseStatusException(UNAUTHORIZED, "Invalid username or password");
        }

        String token = jwtService.generateToken(adminUser.getUsername(), adminUser.getRole());
        OffsetDateTime expiresAt = jwtService.getExpiration(token);
        return new LoginResponse(token, "Bearer", expiresAt);
    }
}
