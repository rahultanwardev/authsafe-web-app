package com.authsafe.backend.dto;

import jakarta.validation.constraints.NotBlank;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class DecryptRequest {

    @NotBlank(message = "masterPassword is required")
    private String masterPassword;
}
