package com.spring.springboot.dto.responses;

import com.spring.springboot.models.TranslatorProfile;
import com.spring.springboot.models.UserProfile;
import lombok.Data;

import java.math.BigDecimal;
import java.time.LocalDateTime;

@Data
public class UserResponeDTO {

    private Long id;
    private String email;
    private String phone;
    private String firstName;
    private String lastName;
    private BigDecimal balance;
    private Double ratings;
    private Integer totalRatings;
    private Boolean isActive;
    private Boolean isDebtor;

    private TranslatorProfile translatorProfile;
    private UserProfile userProfile;

    private LocalDateTime createdAt;
    private LocalDateTime updatedAt;
}