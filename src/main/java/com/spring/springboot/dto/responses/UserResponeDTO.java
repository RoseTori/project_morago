package com.spring.springboot.dto.responses;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
@Builder
public class UserResponeDTO {
    private Long id;
    private String email;
    private String phone;
    private String password;
    private String firstName;
    private String lastName;
    private Double balance;
    private Double ratings;
    private Integer totalRatings;
    private Boolean isActive;
    private Boolean isDebtor;
}
