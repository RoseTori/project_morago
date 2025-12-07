package com.spring.springboot.dto.requests;

import com.spring.springboot.models.User;
import jakarta.persistence.Column;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
@Builder
public class DebtorRequestDTO {


    private String accountHolder;
    private String nameOfBank;
    private Boolean isPaid;
    private Long userId;
}
