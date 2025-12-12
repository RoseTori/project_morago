package com.spring.springboot.dto.responses;

import com.spring.springboot.models.TranslatorProfile;
import com.spring.springboot.models.UserProfile;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.OneToOne;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.math.BigDecimal;
import java.time.LocalDateTime;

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
