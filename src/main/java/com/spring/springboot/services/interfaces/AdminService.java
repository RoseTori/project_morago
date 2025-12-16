package com.spring.springboot.services.interfaces;

import com.spring.springboot.dto.responses.TranslatorVerificationResponseDTO;
import com.spring.springboot.dto.responses.UserResponeDTO;
import com.spring.springboot.dto.responses.WithdrawalResponseDTO;

public interface AdminService {

    UserResponeDTO blockUser(Long userId);
    UserResponeDTO reactivateUser(Long userId);

    TranslatorVerificationResponseDTO approveTranslator(Long translatorProfileId, String note);
    TranslatorVerificationResponseDTO rejectTranslator(Long translatorProfileId, String note);

    WithdrawalResponseDTO approveWithdrawal(Long withdrawalId, String note);
    WithdrawalResponseDTO rejectWithdrawal(Long withdrawalId, String note);
}