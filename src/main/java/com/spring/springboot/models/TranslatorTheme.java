package com.spring.springboot.models;

import com.spring.springboot.models.compositekeys.TranslatorThemeId;
import jakarta.persistence.*;
import lombok.*;

@Entity
@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
@Builder
@Table(name = "translator_themes")
public class TranslatorTheme {
    @EmbeddedId private TranslatorThemeId id;

    @ManyToOne
    @MapsId("translatorId")
    @JoinColumn(name = "translator_id")
    private TranslatorProfile translatorProfile;

    @ManyToOne
    @MapsId("themeId")
    @JoinColumn(name = "theme_id")
    private Theme theme;

}
