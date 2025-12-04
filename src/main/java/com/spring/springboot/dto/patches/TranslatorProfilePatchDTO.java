package com.spring.springboot.dto.patches;

import com.spring.springboot.models.TranslatorProfile;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
@Builder
public class TranslatorProfilePatchDTO {
    private Long translatorProfileId;
}
