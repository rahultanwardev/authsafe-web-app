package com.authsafe.backend.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class VaultRequest {

    @NotBlank(message = "siteName is required")
    @Size(max = 255)
    private String siteName;

    @NotBlank(message = "username is required")
    @Size(max = 255)
    private String username;

    @NotBlank(message = "password is required")
    @Size(min = 1, max = 2048)
    private String password;

    @Size(max = 4000)
    private String notes;

    @NotBlank(message = "masterPassword is required")
    private String masterPassword;
}
