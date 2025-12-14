package com.spring.springboot.dto.requests;

import com.fasterxml.jackson.annotation.JsonProperty;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;
import lombok.*;

import java.math.BigDecimal;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class DepositRequestDTO {

    @NotBlank(message = "accountHolder is required")
    @JsonProperty("accountHolder")
    private String accountHolder;

    @NotBlank(message = "nameOfBank is required")
    @JsonProperty("nameOfBank")
    private String nameOfBank;

    @NotNull(message = "Deposit amount (won) must not be null")
    @Positive(message = "Deposit amount (won) must be greater than 0")
    @JsonProperty("won")
    private BigDecimal won;

    @JsonProperty("status")
    private String status;

    @NotNull(message = "userId must not be null")
    @JsonProperty("userId")
    private Long userId;
}