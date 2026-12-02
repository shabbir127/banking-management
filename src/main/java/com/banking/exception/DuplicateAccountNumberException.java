package com.banking.exception;

public class DuplicateAccountNumberException extends RuntimeException{

    public DuplicateAccountNumberException(String message)
    {
        super(message);
    }
}
