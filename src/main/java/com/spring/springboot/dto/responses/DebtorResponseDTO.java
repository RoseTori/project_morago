package com.spring.springboot.dto.responses;

import com.spring.springboot.models.User;
import jakarta.persistence.Column;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDateTime;

@Data
@AllArgsConstructor
@NoArgsConstructor
@Builder
public class DebtorResponseDTO {

    private Long id;
    private String accountHolder;
    private String nameOfBank;
    private Boolean isPaid;
    private User user;
    private LocalDateTime createdAt;
    private LocalDateTime updatedAt;
}
