package com.spring.springboot.models;

import com.spring.springboot.models.compositekeys.TranslatorLanguageId;
import jakarta.persistence.*;
import lombok.*;

@Entity
@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
@Builder
@Table(name = "translator_languages")
public class TranslatorLanguage {
    @EmbeddedId private TranslatorLanguageId id;
    @ManyToOne
    @MapsId("translatorId")
    @JoinColumn(name = "translator_id")
    private TranslatorProfile translatorProfile;

    @ManyToOne
    @MapsId("languageId")
    @JoinColumn(name = " language_id")
    private  Language language;


}
