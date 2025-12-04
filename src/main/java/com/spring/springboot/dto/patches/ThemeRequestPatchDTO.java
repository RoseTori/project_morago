package com.spring.springboot.dto.patches;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
@Builder
public class ThemeRequestPatchDTO {
    private String name;
    private Long categoryId;
    private Long iconFileId;
}
