package com.spring.springboot.mappers;

import com.spring.springboot.dto.patches.PasswordResetValidationDTO;
import com.spring.springboot.dto.requests.PasswordResetRequestDTO;
import com.spring.springboot.dto.responses.PasswordResetResponseDTO;
import com.spring.springboot.models.PasswordReset;
import org.mapstruct.Mapper;

@Mapper(componentModel = "spring")
public interface PasswordResetMapper {
    PasswordReset toEntity(PasswordResetRequestDTO dto);

    PasswordReset toEntity(PasswordResetValidationDTO dto);

    PasswordResetResponseDTO toResponseDTO(PasswordReset passwordReset);
}
