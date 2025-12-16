package com.spring.springboot.dto.responses;

import com.spring.springboot.models.VerificationStatus;
import lombok.Builder;
import lombok.Data;

import java.time.LocalDateTime;

@Data
@Builder
public class TranslatorVerificationResponseDTO {
    private Long translatorProfileId;
    private VerificationStatus verificationStatus;
    private String verificationNote;
    private LocalDateTime verifiedAt;
}