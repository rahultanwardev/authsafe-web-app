package com.authsafe.backend.dto;

import java.time.Instant;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Getter;

@Getter
@AllArgsConstructor
@Builder
public class VaultResponse {
    private Long id;
    private String siteName;
    private String username;
    private String passwordMasked;
    private String notes;
    private Instant createdAt;
    private Instant updatedAt;
}
