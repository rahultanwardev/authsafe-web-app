package com.authsafe.backend.repository;

import com.authsafe.backend.entity.VaultCredential;
import org.springframework.data.jpa.repository.JpaRepository;

public interface VaultCredentialRepository extends JpaRepository<VaultCredential, Long> {
}
