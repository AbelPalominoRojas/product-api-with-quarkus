package com.ironman.product.util;

import lombok.AccessLevel;
import lombok.NoArgsConstructor;

import java.text.Normalizer;

import static java.util.Optional.ofNullable;

@NoArgsConstructor(access = AccessLevel.PRIVATE)
public class StringHelper {
    public static String normalize(String input) {
        return ofNullable(input)
                .map(value -> Normalizer.normalize(value, Normalizer.Form.NFD))
                .orElse(null);
    }

    public static String removeAccents(String input) {
        return ofNullable(input)
                .map(StringHelper::normalize)
                .map(value -> value.replaceAll("\\p{M}", ""))
                .orElse(null);
    }

    public static String removePunctuation(String input) {
        return ofNullable(input)
                .map(StringHelper::normalize)
                .map(value -> value.replaceAll("\\p{Punct}", ""))
                .orElse(null);
    }

    public static String replaceWhitespace(String input, String replacement) {
        return ofNullable(input)
                .map(StringHelper::normalize)
                .map(value -> value.replaceAll("\\s+", replacement))
                .orElse(null);
    }
}
