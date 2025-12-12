package com.spring.springboot.mappers;

import com.spring.springboot.dto.patches.PasswordResetValidationDTO;
import com.spring.springboot.dto.requests.PasswordResetRequestDTO;
import com.spring.springboot.dto.responses.PasswordResetResponseDTO;
import com.spring.springboot.models.PasswordReset;
import javax.annotation.processing.Generated;
import org.springframework.stereotype.Component;

@Generated(
    value = "org.mapstruct.ap.MappingProcessor",
    date = "2025-12-12T19:02:00+0900",
    comments = "version: 1.5.5.Final, compiler: javac, environment: Java 21.0.9 (Microsoft)"
)
@Component
public class PasswordResetMapperImpl implements PasswordResetMapper {

    @Override
    public PasswordReset toEntity(PasswordResetRequestDTO dto) {
        if ( dto == null ) {
            return null;
        }

        PasswordReset passwordReset = new PasswordReset();

        return passwordReset;
    }

    @Override
    public PasswordReset toEntity(PasswordResetValidationDTO dto) {
        if ( dto == null ) {
            return null;
        }

        PasswordReset passwordReset = new PasswordReset();

        return passwordReset;
    }

    @Override
    public PasswordResetResponseDTO toResponseDTO(PasswordReset passwordReset) {
        if ( passwordReset == null ) {
            return null;
        }

        PasswordResetResponseDTO passwordResetResponseDTO = new PasswordResetResponseDTO();

        return passwordResetResponseDTO;
    }
}
