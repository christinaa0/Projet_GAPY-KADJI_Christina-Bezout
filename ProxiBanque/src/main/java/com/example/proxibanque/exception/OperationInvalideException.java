package com.example.proxibanque.exception;

public class OperationInvalideException extends RuntimeException {
    public OperationInvalideException(String message) {
        super(message);
    }
}
