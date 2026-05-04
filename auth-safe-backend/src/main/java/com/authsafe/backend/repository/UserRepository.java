package com.authsafe.backend.repository;

import com.authsafe.backend.entity.User;
import java.util.Optional;
import org.springframework.data.jpa.repository.JpaRepository;

public interface UserRepository extends JpaRepository<User, Long> {
    Optional<User> findTopByOrderByIdAsc();
}
