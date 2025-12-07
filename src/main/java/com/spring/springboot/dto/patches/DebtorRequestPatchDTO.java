package com.spring.springboot.dto.patches;


import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
@Builder
public class DebtorRequestPatchDTO {

    private Boolean isPaid;
}
