package com.bank.exception;

public class MoneyNotEnoughException extends Exception {

    public MoneyNotEnoughException() {
        super();
    }

    public MoneyNotEnoughException(String message) {
        super(message);
    }

}
