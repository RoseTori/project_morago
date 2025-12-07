package com.spring.springboot.dto.updates;

import com.spring.springboot.models.User;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
@Builder
public class DebtorRequestUpdateDTO {

    private Long id;
    private String accountHolder;
    private String nameOfBank;
    private Boolean isPaid;
    private Long userId
            ;
}
