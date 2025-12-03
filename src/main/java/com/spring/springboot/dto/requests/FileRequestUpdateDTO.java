package com.spring.springboot.dto.requests;

import jakarta.persistence.Column;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
@Builder
public class FileRequestUpdateDTO {

    private Long id;
    private String originalTitle;
    private String path;
    private String type;

}
