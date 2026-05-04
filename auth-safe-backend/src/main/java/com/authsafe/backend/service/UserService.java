package com.authsafe.backend.service;

import com.authsafe.backend.entity.User;
import com.authsafe.backend.exception.InvalidCredentialsException;
import com.authsafe.backend.repository.UserRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
@RequiredArgsConstructor
public class UserService {

    private final UserRepository userRepository;
    private final PasswordEncoder passwordEncoder;

    @Value("${auth.master.seed-password}")
    private String seedMasterPassword;

    @Transactional
    public User getOrCreateMasterUser() {
        return userRepository.findTopByOrderByIdAsc().orElseGet(() -> {
            User user = User.builder()
                    .masterPasswordHash(passwordEncoder.encode(seedMasterPassword))
                    .build();
            return userRepository.save(user);
        });
    }

    public void verifyMasterPassword(String masterPassword) {
        User user = getOrCreateMasterUser();
        if (!passwordEncoder.matches(masterPassword, user.getMasterPasswordHash())) {
            throw new InvalidCredentialsException("Invalid master password");
        }
    }
}
