package com.ironman.product.util;

import lombok.AccessLevel;
import lombok.NoArgsConstructor;

@NoArgsConstructor(access = AccessLevel.PRIVATE)
public class Constant {
    public static final String REPLACEMENT_CHARACTER = "-";

    public static final String MESSAGE_INVALID_INPUT_DATA = "Invalid input data. Verify format and values.";
    public static final String MESSAGE_RESOURCE_NOT_FOUND = "Resource not found. Verify the identifier.";
    public static final String MESSAGE_INTERNAL_ERROR = "Internal server error. Contact administrator.";
    public static final String MESSAGE_UNEXPECTED_ERROR = "Unexpected error. Please try again later.";
}
