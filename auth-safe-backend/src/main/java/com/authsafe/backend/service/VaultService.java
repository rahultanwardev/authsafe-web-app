package com.authsafe.backend.service;

import com.authsafe.backend.dto.DecryptRequest;
import com.authsafe.backend.dto.DecryptResponse;
import com.authsafe.backend.dto.VaultRequest;
import com.authsafe.backend.dto.VaultResponse;
import com.authsafe.backend.entity.VaultCredential;
import com.authsafe.backend.exception.ResourceNotFoundException;
import com.authsafe.backend.repository.VaultCredentialRepository;
import com.authsafe.backend.util.EncryptionUtil;
import java.util.List;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
@RequiredArgsConstructor
public class VaultService {

    private final VaultCredentialRepository vaultCredentialRepository;
    private final UserService userService;
    private final EncryptionUtil encryptionUtil;

    @Transactional(readOnly = true)
    public List<VaultResponse> listAll() {
        return vaultCredentialRepository.findAll().stream().map(this::toResponse).toList();
    }

    @Transactional
    public VaultResponse addCredential(VaultRequest request) {
        userService.verifyMasterPassword(request.getMasterPassword());
        EncryptionUtil.EncryptedPayload payload =
                encryptionUtil.encrypt(request.getPassword(), request.getMasterPassword());

        VaultCredential credential = VaultCredential.builder()
                .siteName(request.getSiteName())
                .username(request.getUsername())
                .encryptedPassword(payload.encryptedPassword())
                .iv(payload.iv())
                .notes(request.getNotes())
                .build();

        return toResponse(vaultCredentialRepository.save(credential));
    }

    @Transactional
    public VaultResponse updateCredential(Long id, VaultRequest request) {
        userService.verifyMasterPassword(request.getMasterPassword());

        VaultCredential credential = vaultCredentialRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Credential not found"));

        credential.setSiteName(request.getSiteName());
        credential.setUsername(request.getUsername());
        credential.setNotes(request.getNotes());

        EncryptionUtil.EncryptedPayload payload =
                encryptionUtil.encrypt(request.getPassword(), request.getMasterPassword());
        credential.setEncryptedPassword(payload.encryptedPassword());
        credential.setIv(payload.iv());

        return toResponse(vaultCredentialRepository.save(credential));
    }

    @Transactional
    public void deleteCredential(Long id, DecryptRequest request) {
        userService.verifyMasterPassword(request.getMasterPassword());
        VaultCredential credential = vaultCredentialRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Credential not found"));
        vaultCredentialRepository.delete(credential);
    }

    @Transactional(readOnly = true)
    public DecryptResponse decryptCredential(Long id, DecryptRequest request) {
        userService.verifyMasterPassword(request.getMasterPassword());
        VaultCredential credential = vaultCredentialRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Credential not found"));

        String decrypted = encryptionUtil.decrypt(
                credential.getEncryptedPassword(),
                credential.getIv(),
                request.getMasterPassword());

        return DecryptResponse.builder().password(decrypted).build();
    }

    private VaultResponse toResponse(VaultCredential credential) {
        return VaultResponse.builder()
                .id(credential.getId())
                .siteName(credential.getSiteName())
                .username(credential.getUsername())
                .passwordMasked(null)
                .notes(credential.getNotes())
                .createdAt(credential.getCreatedAt())
                .updatedAt(credential.getUpdatedAt())
                .build();
    }
}
