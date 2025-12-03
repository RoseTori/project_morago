package com.spring.springboot.dto.requests;


import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
@Builder
public class CategoryRequestUpdateDTO {

    private Long id;
    private String name;
    private Boolean isActive;

}
