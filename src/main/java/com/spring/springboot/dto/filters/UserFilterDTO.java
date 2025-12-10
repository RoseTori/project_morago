package com.spring.springboot.dto.filters;

import com.spring.springboot.models.Role;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDateTime;

@Data
@AllArgsConstructor
@NoArgsConstructor
@Builder
public class UserFilterDTO {
    private Long id;
    private Role role;
    private Boolean isActive;
    private Boolean isDebtor;
    private LocalDateTime fromDate;
    private LocalDateTime toDate;
}
