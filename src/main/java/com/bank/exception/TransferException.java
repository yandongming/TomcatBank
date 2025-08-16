package com.bank.exception;

public class TransferException extends Exception{
    public TransferException() {
        super();
    }

    public TransferException(String message) {
        super(message);
    }
}
