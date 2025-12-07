package com.spring.springboot.dto.patches;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
@Builder
public class PasswordResetValidationDTO {

    @NotBlank(message = "Phone number is required")
    private String phone;

    @NotNull(message = "Reset code is required")
    private Integer resetCode;
}
