package com.gift.and.go.codeTest.exceptions;

import lombok.Data;

@Data
public class FileFormatException extends Exception {
    private String missingField;

    public FileFormatException(String missingField) {
        super(String.format("Missing field: %s", missingField));
        this.missingField = missingField;
    }
}
