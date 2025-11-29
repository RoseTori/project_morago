package com.spring.springboot.models.compositekeys;

import jakarta.persistence.Embeddable;

import java.io.Serializable;
import java.util.Objects;

@Embeddable
public class TranslatorLanguageId implements Serializable {
    private Long translatorId;
    private Long languageId;

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        TranslatorLanguageId that = (TranslatorLanguageId) o;
        return Objects.equals(translatorId, that.translatorId) &&
                Objects.equals(languageId, that.languageId);
    }

    @Override
    public int hashCode() {
        return Objects.hash(translatorId, languageId);
    }
}
