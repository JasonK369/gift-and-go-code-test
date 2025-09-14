package com.gift.and.go.codeTest.exceptions;

import lombok.Data;

@Data
public class DataTypeException extends Exception {
    private String expectedDataType;
    private String actualValue;

    public DataTypeException(String expectedDataType, String actualValue) {
        super(String.format("Data type error: expect: %s, actual value: %s", expectedDataType, actualValue));
        this.expectedDataType = expectedDataType;
        this.actualValue = actualValue;
    }
}
