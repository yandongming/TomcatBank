package com.bank.exception;

public class NoSamePassword extends Exception{
    public NoSamePassword() {
        super();
    }

    public NoSamePassword(String message) {
        super(message);
    }
}
