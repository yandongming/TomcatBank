package com.bank.exception;

public class NoUserException extends Exception {

    public NoUserException() {
        super();
    }

    public NoUserException(String message) {
        super(message);
    }
}
