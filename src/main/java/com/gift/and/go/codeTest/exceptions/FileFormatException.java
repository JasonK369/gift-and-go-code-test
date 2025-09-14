package com.gift.and.go.codeTest.exceptions;

import lombok.Data;

@Data
public class FileFormatException extends Exception {
    public FileFormatException() {
        super("Too many or not enough columns");
    }
}
