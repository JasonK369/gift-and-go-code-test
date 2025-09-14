package com.gift.and.go.codeTest.exceptions;

public class EmptyFileException extends Exception{
    public EmptyFileException(){
        super("File is empty, please check file content");
    }
}
