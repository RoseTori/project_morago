package com.spring.springboot.dto.updates;

import com.spring.springboot.models.User;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.math.BigDecimal;

@Data
@AllArgsConstructor
@NoArgsConstructor
@Builder
public class WithdrawalRequestUpdateDTO {
    private Long id;
    private String accountNumber;
    private String accountHolder;
    private String nameOfBank;
    private BigDecimal sum;
    private String status;
    private User user;

}
