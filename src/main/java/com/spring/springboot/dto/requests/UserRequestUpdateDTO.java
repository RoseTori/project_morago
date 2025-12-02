package com.spring.springboot.dto.requests;

import jakarta.validation.constraints.NotBlank;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
@Builder
public class UserRequestUpdateDTO {


    private Long id;
    private String email;
    private String phone;
    private String firstName;
    private String lastName;
}
