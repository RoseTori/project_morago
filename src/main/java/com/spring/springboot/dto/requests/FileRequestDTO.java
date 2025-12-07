package com.spring.springboot.dto.requests;

import jakarta.persistence.Column;
import jakarta.validation.constraints.NotBlank;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
@Builder
public class FileRequestDTO {

    @NotBlank(message = "Title name is required")
    private String originalTitle;
    private String path;
    private String type;
}
