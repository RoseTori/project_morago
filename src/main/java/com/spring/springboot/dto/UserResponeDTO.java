package com.spring.springboot.dto;

import jakarta.persistence.Column;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.math.BigInteger;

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
