package com.authsafe.backend.service;

import com.authsafe.backend.dto.LoginRequest;
import com.authsafe.backend.dto.LoginResponse;
import com.authsafe.backend.util.JwtUtil;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class AuthService {

    private final UserService userService;
    private final JwtUtil jwtUtil;

    public LoginResponse login(LoginRequest request) {
        userService.verifyMasterPassword(request.getMasterPassword());
        String token = jwtUtil.generateToken("master-user");
        return LoginResponse.builder()
                .token(token)
                .expiresAt(jwtUtil.getExpirationInstant(token))
                .build();
    }
}
