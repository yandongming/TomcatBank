package com.bank.exception;

public class NoToUserException extends Exception{
    public NoToUserException() {
        super();
    }

    public NoToUserException(String message) {
        super(message);
    }
}
