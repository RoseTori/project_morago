package com.spring.springboot.models.compositekeys;

import jakarta.persistence.Embeddable;

import java.io.Serializable;
import java.util.Objects;

@Embeddable
public class TranslatorThemeId implements Serializable {
    private Long translatorId;
    private Long themeId;

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        TranslatorThemeId that = (TranslatorThemeId) o;
        return Objects.equals(translatorId, that.translatorId) &&
                Objects.equals(themeId, that.themeId);
    }

    @Override
    public int hashCode() {
        return Objects.hash(translatorId, themeId);
    }
}
