package com.spring.springboot.controllers;

import com.spring.springboot.dto.responses.TranslatorVerificationResponseDTO;
import com.spring.springboot.dto.responses.UserResponeDTO;
import com.spring.springboot.dto.responses.WithdrawalResponseDTO;
import com.spring.springboot.services.interfaces.AdminService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/admin")
@RequiredArgsConstructor
public class AdminController {

    private final AdminService adminService;

    @PatchMapping("/users/{userId}/block")
    public ResponseEntity<UserResponeDTO> blockUser(@PathVariable Long userId) {
        return ResponseEntity.ok(adminService.blockUser(userId));
    }

    @PatchMapping("/users/{userId}/reactivate")
    public ResponseEntity<UserResponeDTO> reactivateUser(@PathVariable Long userId) {
        return ResponseEntity.ok(adminService.reactivateUser(userId));
    }

    @PatchMapping("/translators/{translatorProfileId}/approve")
    public ResponseEntity<TranslatorVerificationResponseDTO> approveTranslator(
            @PathVariable Long translatorProfileId,
            @RequestParam(required = false) String note) {

        return ResponseEntity.ok(
                adminService.approveTranslator(translatorProfileId, note)
        );
    }

    @PatchMapping("/translators/{translatorProfileId}/reject")
    public ResponseEntity<TranslatorVerificationResponseDTO> rejectTranslator(
            @PathVariable Long translatorProfileId,
            @RequestParam String note) {

        return ResponseEntity.ok(
                adminService.rejectTranslator(translatorProfileId, note)
        );
    }

    @PatchMapping("/withdrawals/{withdrawalId}/approve")
    public ResponseEntity<WithdrawalResponseDTO> approveWithdrawal(
            @PathVariable Long withdrawalId,
            @RequestParam(required = false) String note) {

        return ResponseEntity.ok(
                adminService.approveWithdrawal(withdrawalId, note)
        );
    }

    @PatchMapping("/withdrawals/{withdrawalId}/reject")
    public ResponseEntity<WithdrawalResponseDTO> rejectWithdrawal(
            @PathVariable Long withdrawalId,
            @RequestParam String note) {

        return ResponseEntity.ok(
                adminService.rejectWithdrawal(withdrawalId, note)
        );
    }
}