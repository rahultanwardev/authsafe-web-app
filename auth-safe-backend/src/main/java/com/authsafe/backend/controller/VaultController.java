package com.authsafe.backend.controller;

import com.authsafe.backend.dto.DecryptRequest;
import com.authsafe.backend.dto.DecryptResponse;
import com.authsafe.backend.dto.VaultRequest;
import com.authsafe.backend.dto.VaultResponse;
import com.authsafe.backend.service.VaultService;
import jakarta.validation.Valid;
import java.util.List;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/vault")
@RequiredArgsConstructor
public class VaultController {

    private final VaultService vaultService;

    @GetMapping("/list")
    public ResponseEntity<List<VaultResponse>> listCredentials() {
        return ResponseEntity.ok(vaultService.listAll());
    }

    @PostMapping("/add")
    public ResponseEntity<VaultResponse> addCredential(@Valid @RequestBody VaultRequest request) {
        return ResponseEntity.status(HttpStatus.CREATED).body(vaultService.addCredential(request));
    }

    @PutMapping("/update/{id}")
    public ResponseEntity<VaultResponse> updateCredential(
            @PathVariable Long id,
            @Valid @RequestBody VaultRequest request) {
        return ResponseEntity.ok(vaultService.updateCredential(id, request));
    }

    @DeleteMapping("/delete/{id}")
    public ResponseEntity<Void> deleteCredential(
            @PathVariable Long id,
            @Valid @RequestBody DecryptRequest request) {
        vaultService.deleteCredential(id, request);
        return ResponseEntity.noContent().build();
    }

    @PostMapping("/decrypt/{id}")
    public ResponseEntity<DecryptResponse> decryptCredential(
            @PathVariable Long id,
            @Valid @RequestBody DecryptRequest request) {
        return ResponseEntity.ok(vaultService.decryptCredential(id, request));
    }
}
