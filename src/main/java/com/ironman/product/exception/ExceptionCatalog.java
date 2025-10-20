package com.ironman.product.exception;

import static com.ironman.product.exception.ApplicationException.ExceptionType;

import lombok.Getter;
import lombok.RequiredArgsConstructor;

@Getter
@RequiredArgsConstructor
public enum ExceptionCatalog {
    CATEGORY_NOT_FOUND(
            ExceptionType.NOT_FOUND,
            "category-service",
            "Category with ID %s not found."
    ),
    UNEXPECTED_ERROR(
            ExceptionType.INTERNAL_SERVER_ERROR,
            "exchange-service",
            "An unexpected error occurred during the process."
    );

    private final ApplicationException.ExceptionType exceptionType;
    private final String component;
    private final String message;


    public ApplicationException buildException(Object... args) {
        String formattedMessage = String.format(message, args);
        return ApplicationException.builder()
                .exceptionType(exceptionType)
                .component(component)
                .message(formattedMessage)
                .build();
    }
}
