package com.spring.springboot.mappers;

import com.spring.springboot.dto.patches.PasswordResetValidationDTO;
import com.spring.springboot.dto.requests.PasswordResetRequestDTO;
import com.spring.springboot.dto.responses.PasswordResetResponseDTO;
import com.spring.springboot.models.PasswordReset;
import javax.annotation.processing.Generated;
import org.springframework.stereotype.Component;

@Generated(
    value = "org.mapstruct.ap.MappingProcessor",
    date = "2025-12-07T21:01:56+0900",
    comments = "version: 1.5.5.Final, compiler: javac, environment: Java 21.0.9 (Microsoft)"
)
@Component
public class PasswordResetMapperImpl implements PasswordResetMapper {

    @Override
    public PasswordReset toEntity(PasswordResetRequestDTO dto) {
        if ( dto == null ) {
            return null;
        }

        PasswordReset.PasswordResetBuilder passwordReset = PasswordReset.builder();

        passwordReset.phone( dto.getPhone() );

        return passwordReset.build();
    }

    @Override
    public PasswordReset toEntity(PasswordResetValidationDTO dto) {
        if ( dto == null ) {
            return null;
        }

        PasswordReset.PasswordResetBuilder passwordReset = PasswordReset.builder();

        passwordReset.phone( dto.getPhone() );
        passwordReset.resetCode( dto.getResetCode() );

        return passwordReset.build();
    }

    @Override
    public PasswordResetResponseDTO toResponseDTO(PasswordReset passwordReset) {
        if ( passwordReset == null ) {
            return null;
        }

        PasswordResetResponseDTO.PasswordResetResponseDTOBuilder passwordResetResponseDTO = PasswordResetResponseDTO.builder();

        passwordResetResponseDTO.id( passwordReset.getId() );
        passwordResetResponseDTO.phone( passwordReset.getPhone() );
        passwordResetResponseDTO.token( passwordReset.getToken() );
        passwordResetResponseDTO.resetCode( passwordReset.getResetCode() );

        return passwordResetResponseDTO.build();
    }
}
