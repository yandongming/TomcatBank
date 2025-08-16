package com.bank.exception;

public class NotMoney extends Exception{
    public NotMoney() {
        super();
    }

    public NotMoney(String message) {
        super(message);
    }
}
