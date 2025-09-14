package com.gift.and.go.codeTest.exceptions;

public class EmptyOutputException extends Exception{
    public EmptyOutputException(){
        super("There is no output");
    }
}
